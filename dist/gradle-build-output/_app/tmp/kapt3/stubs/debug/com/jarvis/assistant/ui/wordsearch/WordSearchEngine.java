package com.jarvis.assistant.ui.wordsearch;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bJ+\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0002\u00a2\u0006\u0002\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002\u00a2\u0006\u0002\u0010\u0019J7\u0010\u001a\u001a\u0004\u0018\u00010\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\t\u00a2\u0006\u0002\u0010\u001dJ\'\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\t\u00a2\u0006\u0002\u0010!JC\u0010\"\u001a\u00020\u001f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010\'\u001a\u00020$H\u0002\u00a2\u0006\u0002\u0010(J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/jarvis/assistant/ui/wordsearch/WordSearchEngine;", "", "random", "Lkotlin/random/Random;", "<init>", "(Lkotlin/random/Random;)V", "categoryWords", "", "", "", "directions", "Lcom/jarvis/assistant/ui/wordsearch/WordCell;", "generatePuzzle", "Lcom/jarvis/assistant/ui/wordsearch/WordSearchPuzzle;", "difficulty", "Lcom/jarvis/assistant/ui/wordsearch/WordSearchDifficulty;", "category", "placeWord", "board", "", "", "word", "([[CLjava/lang/String;)Ljava/util/List;", "fillEmptyCells", "", "([[C)V", "validateSelection", "selectedCells", "targetWords", "(Ljava/util/List;[[CLjava/util/List;)Ljava/lang/String;", "validateBoard", "", "words", "([[CLjava/util/List;)Z", "matchWord", "startingRow", "", "startingColumn", "deltaRow", "deltaColumn", "([[CLjava/lang/String;IIII)Z", "categoryNames", "app_debug"})
public final class WordSearchEngine {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.random.Random random = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, java.util.List<java.lang.String>> categoryWords = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.ui.wordsearch.WordCell> directions = null;
    
    public WordSearchEngine(@org.jetbrains.annotations.NotNull()
    kotlin.random.Random random) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.jarvis.assistant.ui.wordsearch.WordSearchPuzzle generatePuzzle(@org.jetbrains.annotations.NotNull()
    com.jarvis.assistant.ui.wordsearch.WordSearchDifficulty difficulty, @org.jetbrains.annotations.NotNull()
    java.lang.String category) {
        return null;
    }
    
    private final java.util.List<com.jarvis.assistant.ui.wordsearch.WordCell> placeWord(char[][] board, java.lang.String word) {
        return null;
    }
    
    private final void fillEmptyCells(char[][] board) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String validateSelection(@org.jetbrains.annotations.NotNull()
    java.util.List<com.jarvis.assistant.ui.wordsearch.WordCell> selectedCells, @org.jetbrains.annotations.NotNull()
    char[][] board, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> targetWords) {
        return null;
    }
    
    public final boolean validateBoard(@org.jetbrains.annotations.NotNull()
    char[][] board, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> words) {
        return false;
    }
    
    private final boolean matchWord(char[][] board, java.lang.String word, int startingRow, int startingColumn, int deltaRow, int deltaColumn) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> categoryNames() {
        return null;
    }
    
    public WordSearchEngine() {
        super();
    }
}