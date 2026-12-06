package com.example.util

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

object SoundEffectsHelper {
    private val scope = CoroutineScope(Dispatchers.Default)

    /**
     * Correct answers are quiet and subtle (no audio sound effect played).
     */
    fun playCorrectSound() {
        // Keep correct answers quiet/subtle per instructions
    }

    /**
     * Play a distinct, audible sound effect ONLY when the answer is WRONG.
     * Generates a clear, unmistakable buzz/error tone for immediate feedback.
     */
    fun playWrongSound() {
        scope.launch {
            try {
                val sampleRate = 44100
                // Distinct, prominent error tone (220Hz descending to 180Hz)
                val note1 = generateTone(sampleRate, 220.0, 0.12, volume = 0.35)
                val note2 = generateTone(sampleRate, 175.0, 0.18, volume = 0.40)
                val combined = note1 + note2
                playPcm(combined, sampleRate)
            } catch (_: Exception) {
                // Ignore if audio device is busy
            }
        }
    }

    private fun generateTone(
        sampleRate: Int,
        freqHz: Double,
        durationSec: Double,
        volume: Double = 0.3
    ): ShortArray {
        val numSamples = (sampleRate * durationSec).toInt()
        val samples = ShortArray(numSamples)
        val attackSamples = (sampleRate * 0.02).toInt().coerceAtLeast(1)
        val decaySamples = (sampleRate * 0.06).toInt().coerceAtLeast(1)

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // Sine wave
            var sample = sin(2.0 * Math.PI * freqHz * t)

            // Smooth linear attack and exponential decay envelope
            val envelope = when {
                i < attackSamples -> i.toDouble() / attackSamples
                i > numSamples - decaySamples -> (numSamples - i).toDouble() / decaySamples
                else -> 1.0
            }

            sample *= envelope * volume
            samples[i] = (sample * Short.MAX_VALUE).toInt().coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return samples
    }

    private fun playPcm(pcmData: ShortArray, sampleRate: Int) {
        val bufferSize = pcmData.size * 2
        val audioTrack = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferSize)
            .setTransferMode(AudioTrack.MODE_STATIC)
            .build()

        audioTrack.write(pcmData, 0, pcmData.size)
        audioTrack.play()

        // Release resources after audio finishes playing
        scope.launch {
            kotlinx.coroutines.delay((pcmData.size.toDouble() / sampleRate * 1000).toLong() + 100)
            try {
                audioTrack.stop()
                audioTrack.release()
            } catch (_: Exception) {}
        }
    }
}
