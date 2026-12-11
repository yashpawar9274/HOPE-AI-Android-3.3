package com.jarvis.assistant.ui.wordsearch;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u001aH\u0002J\b\u0010#\u001a\u00020\u001aH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u000eH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010\'\u001a\u00020\u001aH\u0002J\b\u0010(\u001a\u00020\u001aH\u0002J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u001aH\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2 = {"Lcom/jarvis/assistant/ui/wordsearch/WordSearchActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/jarvis/assistant/databinding/ActivityWordSearchBinding;", "random", "Lkotlin/random/Random;", "engine", "Lcom/jarvis/assistant/ui/wordsearch/WordSearchEngine;", "currentPuzzle", "Lcom/jarvis/assistant/ui/wordsearch/WordSearchPuzzle;", "selectedCells", "", "Lcom/jarvis/assistant/ui/wordsearch/WordCell;", "foundWords", "", "", "gamePaused", "", "hintCells", "", "currentDifficulty", "Lcom/jarvis/assistant/ui/wordsearch/WordSearchDifficulty;", "currentCategory", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "startNewGame", "restartCurrentGame", "generatePuzzle", "difficulty", "category", "renderBoard", "renderWordList", "toggleCellSelection", "cell", "evaluateSelection", "refreshBoardSelection", "showHint", "togglePause", "refreshStatus", "dpToPx", "", "dp", "app_debug"})
public final class WordSearchActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.jarvis.assistant.databinding.ActivityWordSearchBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.random.Random random = null;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.ui.wordsearch.WordSearchEngine engine = null;
    private com.jarvis.assistant.ui.wordsearch.WordSearchPuzzle currentPuzzle;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.jarvis.assistant.ui.wordsearch.WordCell> selectedCells = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Set<java.lang.String> foundWords = null;
    private boolean gamePaused = false;
    @org.jetbrains.annotations.NotNull()
    private java.util.Set<com.jarvis.assistant.ui.wordsearch.WordCell> hintCells;
    @org.jetbrains.annotations.NotNull()
    private com.jarvis.assistant.ui.wordsearch.WordSearchDifficulty currentDifficulty = com.jarvis.assistant.ui.wordsearch.WordSearchDifficulty.EASY;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentCategory = "General Vocabulary";
    
    public WordSearchActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void startNewGame() {
    }
    
    private final void restartCurrentGame() {
    }
    
    private final void generatePuzzle(com.jarvis.assistant.ui.wordsearch.WordSearchDifficulty difficulty, java.lang.String category) {
    }
    
    private final void renderBoard() {
    }
    
    private final void renderWordList() {
    }
    
    private final void toggleCellSelection(com.jarvis.assistant.ui.wordsearch.WordCell cell) {
    }
    
    private final void evaluateSelection() {
    }
    
    private final void refreshBoardSelection() {
    }
    
    private final void showHint() {
    }
    
    private final void togglePause() {
    }
    
    private final void refreshStatus() {
    }
    
    private final int dpToPx(int dp) {
        return 0;
    }
}