/**
 * TypeScript Schema Definitions for High School (Grades 9-12) English Curriculum
 * Maarif Modeli (9, 10, 11) & Klasik Müfredat (12)
 */

export type PartOfSpeech = "n" | "v" | "adj" | "adv" | "phr" | "idiom" | "prep";

export interface VocabWordItem {
  /** English vocabulary word or phrasal verb */
  english: string;
  /** Turkish translation / meaning */
  turkish: string;
  /** Part of speech category */
  partOfSpeech?: PartOfSpeech;
  /** Example sentence illustrating contextual usage */
  exampleSentence?: string;
  /** Visual representative emoji */
  emoji?: string;
}

export type HighSchoolCefrLevel = "B1.1" | "B1.2" | "B1.3" | "B2.1";
export type CurriculumModel = "Maarif Modeli" | "Klasik Müfredat";

export type ModuleState = "Ready" | "Coming Soon";

export interface HighSchoolModule {
  id: "vocabulary" | "grammar" | "reading" | "listening" | "test";
  title: string;
  status: ModuleState;
  isAvailable: boolean;
  description: string;
}

export interface HighSchoolTheme {
  grade: 9 | 10 | 11 | 12;
  themeNumber: number;
  title: string;
  turkishTitle: string;
  cefrLevel: HighSchoolCefrLevel;
  curriculumModel: CurriculumModel;
  emoji: string;
  description: string;
  /** Extensible array of vocabulary words */
  words: VocabWordItem[];
  /** Active modules under this theme */
  modules: HighSchoolModule[];
}

/**
 * Example helper to create a new single-line vocabulary word:
 * export const sampleWord: VocabWordItem = {
 *   english: "curriculum",
 *   turkish: "müfredat, öğretim programı",
 *   partOfSpeech: "n",
 *   exampleSentence: "The new national curriculum focuses on interactive skills.",
 *   emoji: "📚"
 * };
 */
