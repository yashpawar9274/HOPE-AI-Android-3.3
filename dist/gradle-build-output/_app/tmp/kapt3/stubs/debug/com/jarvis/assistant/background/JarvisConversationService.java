package com.jarvis.assistant.background;

/**
 * Owns the *entire* HOPE conversation lifecycle: the microphone, the audio
 * player, the Gemini Live WebSocket, the 120-second inactivity timer, and the
 * wake-word standby listener.
 *
 * This intentionally does NOT live inside the Activity/ViewModel. When the
 * user removes the app from Recents (or the screen turns off), Android
 * destroys the Activity and its ViewModel - if the live session lived there,
 * the conversation would die with it. Because everything here is owned by a
 * foreground service instead, the mic stays on and HOPE keeps talking
 * normally even with the app closed. The Activity/ViewModel only *observes*
 * this service's state through the companion StateFlows below; they never
 * own the audio pipeline.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00be\u00022\u00020\u0001:\u0006\u00be\u0002\u00bf\u0002\u00c0\u0002B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\t\u0010\u0082\u0001\u001a\u00020\tH\u0002J\t\u0010\u0083\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0084\u0001\u001a\u000201H\u0002J\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00102\u0007\u0010\u0086\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u008a\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u001b\u0010\u008d\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u00102\u0007\u0010\u008e\u0001\u001a\u00020\tH\u0002J\u0012\u0010\u008f\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u001b\u0010\u0090\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0001\u001a\u00020\u00102\u0007\u0010\u0092\u0001\u001a\u00020\u0010H\u0002J\u0014\u0010\u0093\u0001\u001a\u00030\u008c\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\u0012\u0010\u0096\u0001\u001a\u00020\u00102\u0007\u0010\u0097\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u0098\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u0099\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u001c\u0010\u009a\u0001\u001a\u00020\t2\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u009e\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u009f\u0001\u001a\u00020\tH\u0002J\b\u0010\u00a0\u0001\u001a\u00030\u008c\u0001J\u0007\u0010\u00a3\u0001\u001a\u00020\tJ\n\u0010\u00b7\u0001\u001a\u00030\u008c\u0001H\u0016J\u001b\u0010\u00b8\u0001\u001a\u0002012\u0007\u0010\u00b9\u0001\u001a\u00020\t2\u0007\u0010\u00ba\u0001\u001a\u00020\tH\u0002J\t\u0010\u00bb\u0001\u001a\u00020\tH\u0002J\u0007\u0010\u00bc\u0001\u001a\u00020\tJ\b\u0010\u00bd\u0001\u001a\u00030\u008c\u0001J\'\u0010\u00be\u0001\u001a\u0002012\n\u0010\u00bf\u0001\u001a\u0005\u0018\u00010\u00c0\u00012\u0007\u0010\u00c1\u0001\u001a\u0002012\u0007\u0010\u00c2\u0001\u001a\u000201H\u0016J\u0010\u0010\u00c3\u0001\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0003\u0010\u00c4\u0001J\u0015\u0010\u00c5\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u00c6\u0001\u001a\u00020\tH\u0002J,\u0010\u00c7\u0001\u001a\u00030\u008c\u00012\u000e\u0010\u00c8\u0001\u001a\t\u0012\u0004\u0012\u00020-0\u00c9\u00012\u0007\u0010\u00ca\u0001\u001a\u00020\u00072\u0007\u0010\u00cb\u0001\u001a\u00020\tH\u0002J\n\u0010\u00cc\u0001\u001a\u00030\u008c\u0001H\u0002J&\u0010\u00d3\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00d4\u0001\u001a\u00020\u00102\u0007\u0010\u00d5\u0001\u001a\u00020\u00102\b\u0010\u00d6\u0001\u001a\u00030\u00d7\u0001H\u0002J&\u0010\u00d8\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u00d9\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0003\u0010\u00da\u0001J:\u0010\u00db\u0001\u001a\u00020\t2\u0007\u0010\u00d5\u0001\u001a\u00020\u00102\u001f\u0010\u00dc\u0001\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0\u00de\u0001\u0012\u0006\u0012\u0004\u0018\u00010A0\u00dd\u0001H\u0082@\u00a2\u0006\u0003\u0010\u00df\u0001J\u0012\u0010\u00e0\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J0\u0010\u00e1\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u00d9\u00012\b\u0010\u00e2\u0001\u001a\u00030\u00e3\u00012\u0007\u0010\u00e4\u0001\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0003\u0010\u00e5\u0001J\u0012\u0010\u00e6\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u00e7\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00e8\u0001\u001a\u00020\tH\u0002J\u0012\u0010\u00e9\u0001\u001a\u00020\t2\u0007\u0010\u00ea\u0001\u001a\u00020-H\u0002J\u001c\u0010\u00eb\u0001\u001a\u00020\t2\u000b\b\u0002\u0010\u00ec\u0001\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0003\u0010\u00ed\u0001J\u001c\u0010\u00ee\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00ef\u0001\u001a\u00020-2\u0007\u0010\u00f0\u0001\u001a\u00020\tH\u0002J\"\u0010\u00f1\u0001\u001a\u00030\u008c\u00012\u000b\b\u0002\u0010\u00ef\u0001\u001a\u0004\u0018\u00010-2\t\b\u0002\u0010\u00f0\u0001\u001a\u00020\tH\u0002J\n\u0010\u00f2\u0001\u001a\u00030\u008c\u0001H\u0002J\u0013\u0010\u00f3\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00ea\u0001\u001a\u00020-H\u0002J\u0013\u0010\u00f4\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00ea\u0001\u001a\u00020-H\u0002J\u001c\u0010\u00f5\u0001\u001a\u00030\u008c\u00012\u0010\b\u0002\u0010\u00c8\u0001\u001a\t\u0012\u0004\u0012\u00020-0\u00c9\u0001H\u0002J\t\u0010\u00f6\u0001\u001a\u00020\tH\u0002J\n\u0010\u00f7\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00f8\u0001\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00f9\u0001\u001a\u00030\u008c\u0001H\u0002J\u0013\u0010\u00fa\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00fb\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u00fc\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00fd\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u00fe\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u00ff\u0001\u001a\u00020\u0010H\u0002J\u001d\u0010\u0080\u0002\u001a\u00030\u008c\u00012\b\u0010\u0081\u0002\u001a\u00030\u00d2\u00012\u0007\u0010\u0082\u0002\u001a\u00020\u0010H\u0002J\u0014\u0010\u0083\u0002\u001a\u00030\u008c\u00012\b\u0010\u0084\u0002\u001a\u00030\u0085\u0002H\u0002J/\u0010\u0086\u0002\u001a\u00030\u008c\u00012\b\u0010\u0087\u0002\u001a\u00030\u0088\u00022\b\u0010\u0089\u0002\u001a\u00030\u008a\u00022\b\u0010\u0084\u0002\u001a\u00030\u0085\u0002H\u0082@\u00a2\u0006\u0003\u0010\u008b\u0002J\u0013\u0010\u008c\u0002\u001a\u00030\u008c\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\n\u0010\u008d\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u008e\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u008f\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0090\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0091\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0092\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u0093\u0002\u001a\u00030\u008c\u0001H\u0002J\u0013\u0010\u0097\u0002\u001a\u00030\u008c\u00012\u0007\u0010\u0098\u0002\u001a\u00020\tH\u0002J\u0013\u0010\u0099\u0002\u001a\u00030\u008c\u00012\u0007\u0010\u00fd\u0001\u001a\u00020\u0010H\u0002J\u0015\u0010\u009a\u0002\u001a\u00030\u008c\u00012\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u0010H\u0002J\'\u0010\u009d\u0002\u001a\u00030\u008c\u00012\b\u0010\u009e\u0002\u001a\u00030\u009f\u00022\u0006\u0010\n\u001a\u00020\u00072\t\b\u0002\u0010\u00a0\u0002\u001a\u00020\tH\u0002J\u001b\u0010\u00a1\u0002\u001a\u00030\u008c\u00012\u0007\u0010\u00a2\u0002\u001a\u00020C2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\n\u0010\u00a3\u0002\u001a\u00030\u008c\u0001H\u0002J\u0013\u0010\u00a4\u0002\u001a\u00020\u00102\b\u0010\u009e\u0002\u001a\u00030\u009f\u0002H\u0002J\n\u0010\u00a5\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00a6\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00a7\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00a8\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00a9\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00aa\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00ab\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00ac\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00ad\u0002\u001a\u00030\u008c\u0001H\u0016J\u0012\u0010\u00ae\u0002\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u00af\u0002\u001a\u00030\u00b0\u00022\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0013\u0010\u00b1\u0002\u001a\u00020\u00102\b\u0010\u00d6\u0001\u001a\u00030\u00d7\u0001H\u0002J\u001b\u0010\u00b2\u0002\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\u00102\u0007\u0010\u00b3\u0002\u001a\u00020\u0010H\u0002J\n\u0010\u00b4\u0002\u001a\u00030\u008c\u0001H\u0002J\t\u0010\u00b5\u0002\u001a\u00020\tH\u0002J\u0016\u0010\u00b6\u0002\u001a\u00030\u008c\u00012\n\u0010\u00b7\u0002\u001a\u0005\u0018\u00010\u00c0\u0001H\u0016J\u0018\u0010\u00b8\u0002\u001a\u0005\u0018\u00010\u00b9\u00022\n\u0010\u00bf\u0001\u001a\u0005\u0018\u00010\u00c0\u0001H\u0016J\n\u0010\u00ba\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00bb\u0002\u001a\u00030\u008c\u0001H\u0002J\n\u0010\u00bc\u0002\u001a\u00030\u00bd\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00060#j\u0002`$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00060#j\u0002`$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020-0FX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020-0FX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010U\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020-0WX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010i\u001a\b\u0012\u0004\u0012\u00020-0FX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00100FX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u000201X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u000204X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u000204X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u000201X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u000201X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u000201X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020~X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0080\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00a1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010WX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u00a4\u0001\u001a\u0005\u0018\u00010\u00a5\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u00a6\u0001\u001a\n\u0018\u00010\u00a7\u0001R\u00030\u00a8\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u00a9\u0001\u001a\n\u0018\u00010\u00aa\u0001R\u00030\u00ab\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ac\u0001\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u000201X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ae\u0001\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u00af\u0001\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u00b0\u0001\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0005\n\u0003\u0010\u00b1\u0001R\u0010\u0010\u00b2\u0001\u001a\u00030\u00b3\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u00b4\u0001\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0005\n\u0003\u0010\u00b1\u0001R\u0012\u0010\u00b5\u0001\u001a\u0005\u0018\u00010\u00b6\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00cd\u0001\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ce\u0001\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00cf\u0001\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00d0\u0001\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u00d1\u0001\u001a\u0005\u0018\u00010\u00d2\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0094\u0002\u001a\u00030\u0095\u0002X\u0082\u0004\u00a2\u0006\u0005\n\u0003\u0010\u0096\u0002R\u0011\u0010\u009c\u0002\u001a\u0004\u0018\u00010AX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u00c1\u0002"}, d2 = {"Lcom/jarvis/assistant/background/JarvisConversationService;", "Landroid/app/Service;", "<init>", "()V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "conversationGeneration", "", "isCurrentConversation", "", "generation", "taskProgressOverlay", "Lcom/jarvis/assistant/ui/agent/TaskProgressOverlay;", "taskProgressOverlayJob", "Lkotlinx/coroutines/Job;", "overlayPermissionWarningTaskId", "", "preferences", "Lcom/jarvis/assistant/data/preferences/AppPreferences;", "getPreferences", "()Lcom/jarvis/assistant/data/preferences/AppPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "pendingPersonaChoice", "Lcom/jarvis/assistant/background/PendingPersonaChoice;", "pendingPersonaHandoff", "Lcom/jarvis/assistant/background/PendingPersonaHandoff;", "audioRecorder", "Lcom/jarvis/assistant/audio/AudioRecorder;", "audioPlayer", "Lcom/jarvis/assistant/audio/AudioPlayer;", "liveWebSocket", "Lcom/jarvis/assistant/network/GeminiLiveWebSocket;", "inactivityJob", "currentTurnAssistantText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "currentTurnUserText", "lastUserSpeechDetectedTime", "lastAssistantActivityTime", "lastPlaybackEndTime", "voiceBargeInDetector", "Lcom/jarvis/assistant/audio/VoiceBargeInDetector;", "bargeInAudioBuffer", "Ljava/util/ArrayDeque;", "", "hasSpeechInCurrentUtterance", "hasSignalledUtteranceEnd", "consecutiveVoicedFrames", "", "totalVoicedFramesInCurrentUtterance", "ambientNoiseFloor", "", "thinkingTimeoutJob", "isPendingBackgroundTransition", "suppressAudioUntilTurnComplete", "smartClipboardHandledCurrentTurn", "smartClipboardJob", "isExecutingTool", "currentUtteranceAudioStream", "Lcom/jarvis/assistant/background/JarvisConversationService$WipingByteArrayOutputStream;", "isCurrentTurnOwnerVoiceVerified", "ownerVerificationGeneration", "speakerMatchRequestedForTurn", "speakerEmbeddingLock", "", "speakerEmbeddingForTurn", "", "speakerInputLock", "speakerPendingInputAudio", "", "speakerPendingInputBytes", "speakerGateActiveForTurn", "speakerContextPrepared", "speakerContextSent", "speakerPendingContext", "speakerProfileData", "Lcom/jarvis/assistant/audio/SpeakerProfileData;", "pendingWakeSpeakerContext", "ownerGatedAudioLock", "ownerGatedAudio", "ownerGatedAudioBytes", "ownerGatedAudioOverflow", "ownerInputAudioLock", "ownerInputAudioSentBytes", "preSpeechRingBuffer", "preConnectAudioQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "preConnectAudioLock", "lastCompletedTaskSummary", "lastVerifiedCompletionAt", "lastOpenedWebUrl", "lastOpenedWebTime", "isAutonomousTaskRunning", "autonomousTaskGoal", "bulkEndOfListVerified", "bulkNoProgressScrollCount", "lastBulkScreenSignature", "Lcom/jarvis/assistant/automation/agent/ScreenSignature;", "autonomousStepCount", "autonomousContinuationAttempts", "autonomousWaitingForUser", "autoResumeAwaitingResponse", "isAutonomousContinuationTurn", "autonomousAudioLock", "autonomousAudioBuffer", "autonomousAudioBufferBytes", "autonomousSpokenFingerprints", "autonomousSpokenUpdateCount", "lastResponseTimedOut", "isGoogleFlowCreationTask", "flowPromptVerified", "flowGenerationVerified", "lastVerifiedFlowPrompt", "autonomousLoopJob", "MAX_AUTONOMOUS_STEPS", "VAD_MIN_THRESHOLD", "VAD_NOISE_MULTIPLIER", "VAD_START_FRAMES", "VAD_MIN_UTTERANCE_FRAMES", "autonomousHardStop", "consecutiveToolFailures", "MAX_CONSECUTIVE_FAILURES", "lastToolSignature", "sameToolRepeatCount", "toolExecutionMutex", "Lkotlinx/coroutines/sync/Mutex;", "activeToolJobs", "Ljava/util/concurrent/CopyOnWriteArrayList;", "activeToolJob", "isInstagramBulkTask", "automationToolTimeoutMs", "autonomousTaskStepLimit", "expectedPackageForTask", "goal", "isExplicitContinuationUtterance", "text", "assistantNeedsUserDecision", "response", "rememberAutonomousSpokenUpdate", "", "shouldSpeakAutonomousUpdate", "isFinalResult", "autonomousSpeechFingerprint", "areSimilarAutonomousUpdates", "first", "second", "setConversationState", "state", "Lcom/jarvis/assistant/data/model/ConversationState;", "mergeCurrentUserTranscript", "incomingText", "recordPersonaAddressing", "requiresPersonaHandoff", "requestPersonaSwitch", "target", "Lcom/jarvis/assistant/ai/AssistantPersona;", "userText", "schedulePersonaSessionRestart", "ownerVoiceVerified", "cancelAllActiveTools", "pendingToolCalls", "Lcom/jarvis/assistant/background/JarvisConversationService$PendingToolCall;", "canSendVideoFrame", "voskSpeechService", "Lorg/vosk/android/SpeechService;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "standbyActivatedTime", "wakeListenErrorCount", "pendingStandbyAfterReply", "standbyAfterReplyJob", "pendingWakeActivationId", "Ljava/lang/Long;", "voiceConversationCoordinator", "Lcom/jarvis/assistant/voice/VoiceConversationCoordinator;", "activeVoiceActivationId", "headsetAudioRouter", "Lcom/jarvis/assistant/audio/HeadsetAudioRouter;", "onCreate", "foregroundTypes", "includeProjection", "includeCameraAndLocation", "ensureMicrophoneForegroundService", "elevateToMediaProjection", "demoteFromMediaProjection", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "generateCurrentSystemPrompt", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beginActiveConversation", "wakeTriggered", "beginVoiceBargeIn", "initialAudio", "", "now", "headsetConnected", "clearBargeInAudioBuffer", "lastHandledCommandText", "lastHandledAssistantCommand", "hasExecutedCommandInCurrentTurn", "lastCommandExecutionTime", "pendingGenericCommand", "Lcom/jarvis/assistant/automation/command/JarvisCommand;", "handleToolCallExecution", "callId", "name", "args", "Lorg/json/JSONObject;", "verifyTaskCompletionLocally", "Lkotlin/Pair;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeSerializedTaskMutation", "operation", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFlowCreationIntent", "waitForWebDestination", "orchestrator", "Lcom/jarvis/assistant/vision/VisualTaskOrchestrator;", "expectedUrl", "(Lcom/jarvis/assistant/vision/VisualTaskOrchestrator;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isStopCommand", "processPendingToolCalls", "verified", "holdOwnerGatedAudio", "pcmData", "authorizeOwnerVoiceTurn", "expectedGeneration", "(Ljava/lang/Long;)Z", "flushVerifiedOwnerInputAudio", "currentChunk", "chunkBufferedInUtterance", "flushVerifiedOwnerInputAudioLocked", "resetOwnerInputAudioPosition", "sendMicAudioChunk", "sendMicAudioChunkDirect", "resetSpeakerInputGate", "isSpeakerContextPrepared", "flushSpeakerGatedAudioIfReady", "releaseOwnerGatedAudio", "discardOwnerGatedAudio", "checkAndExecuteCommand", "userSpeech", "announce", "message", "checkAssistantTextForCommands", "assistantText", "executeDetectedCommand", "command", "source", "handleSmartClipboardRequest", "request", "Lcom/jarvis/assistant/clipboard/SmartClipboardRequest;", "analyzeRequestedClipboard", "app", "Lcom/jarvis/assistant/JarvisApp;", "content", "Lcom/jarvis/assistant/clipboard/ClipboardContent;", "(Lcom/jarvis/assistant/JarvisApp;Lcom/jarvis/assistant/clipboard/ClipboardContent;Lcom/jarvis/assistant/clipboard/SmartClipboardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speakSmartClipboard", "finalizeTurn", "stopActiveConversation", "startInactivityTimer", "scheduleStandbyAfterReply", "enterStandby", "exitStandbyListening", "startWakeListening", "voskListener", "Lorg/vosk/android/RecognitionListener;", "Lorg/vosk/android/RecognitionListener;", "scheduleWakeListenerRestart", "retryAfterError", "failStandbyListening", "checkVoskHypothesis", "hypothesisJson", "currentFocusRequest", "sendSpeakerAddressingContext", "match", "Lcom/jarvis/assistant/audio/SpeakerMatch;", "allowDisabled", "cacheSpeakerEmbedding", "vector", "clearSpeakerEmbedding", "createSpeakerAddressingContext", "requestAudioDuckFocus", "abandonAudioDuckFocus", "onWakeWordDetected", "vibrateBriefly", "fullStop", "acquireWakeLock", "releaseWakeLock", "releaseWifiLock", "onDestroy", "isExplicitStandbyCommand", "copyExplicitTextToClipboard", "Lcom/jarvis/assistant/voice/VoiceClipboardResult;", "normalizedArgsSignature", "containsPhrase", "phrase", "minimizeToHomeScreen", "isPhoneCallActive", "onTaskRemoved", "rootIntent", "onBind", "Landroid/os/IBinder;", "createChannel", "updateNotification", "buildNotification", "Landroid/app/Notification;", "Companion", "PendingToolCall", "WipingByteArrayOutputStream", "app_debug"})
public final class JarvisConversationService extends android.app.Service {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_START_CONVERSATION = "com.jarvis.assistant.START_CONVERSATION";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP_ALL = "com.jarvis.assistant.STOP_ALL";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_ENTER_STANDBY = "com.jarvis.assistant.ENTER_STANDBY";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "jarvis_conversation";
    private static final int NOTIFICATION_ID = 41;
    
    /**
     * After HOPE's last reply (or task activity) the session stays open this long for a follow-up
     * without saying "Hey HOPE" again. After that HOPE goes back to wake-word standby and ignores
     * everything else (e.g. the owner talking to a friend).
     */
    private static final long FOLLOW_UP_WINDOW_MS = 30000L;
    
    /**
     * Never wait longer than this for the owner to finish a sentence before returning to standby.
     */
    private static final long FOLLOW_UP_GRACE_MS = 20000L;
    private static final long STANDBY_COOLDOWN_MS = 2500L;
    private static final int MAX_SPEAKER_PENDING_AUDIO_BYTES = 600000;
    private static final long PERSONA_CHOICE_TIMEOUT_MS = 120000L;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.jarvis.assistant.background.JarvisConversationService activeInstance;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSessionOn = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSessionOn = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isStandby = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isStandby = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.background.JarvisLiveError> _liveError = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.background.JarvisLiveError> liveError = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.data.model.ConversationState> _conversationState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.data.model.ConversationState> conversationState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.data.model.HopeAssistantState> _voiceAssistantState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.data.model.HopeAssistantState> voiceAssistantState = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _connectionStatus = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.String> connectionStatus = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Float> _audioLevel = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Float> audioLevel = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.jarvis.assistant.audio.AudioFrequencyData> _audioFrequency = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.audio.AudioFrequencyData> audioFrequency = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _liveUserTranscript = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.String> liveUserTranscript = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _liveAssistantResponse = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.String> liveAssistantResponse = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _activePersonaName = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.String> activePersonaName = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableSharedFlow<java.lang.String> _events = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.SharedFlow<java.lang.String> events = null;
    
    /**
     * True once a wake word has just brought the conversation back, for a one-off UI toast.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> _wakeEvents = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.SharedFlow<kotlin.Unit> wakeEvents = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isScreenSharing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @kotlin.jvm.Volatile()
    private volatile long conversationGeneration = 0L;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.ui.agent.TaskProgressOverlay taskProgressOverlay;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job taskProgressOverlayJob;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String overlayPermissionWarningTaskId;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy preferences$delegate = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jarvis.assistant.background.PendingPersonaChoice pendingPersonaChoice;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jarvis.assistant.background.PendingPersonaHandoff pendingPersonaHandoff;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.audio.AudioRecorder audioRecorder;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.audio.AudioPlayer audioPlayer;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.network.GeminiLiveWebSocket liveWebSocket;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job inactivityJob;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.StringBuilder currentTurnAssistantText = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.StringBuilder currentTurnUserText = null;
    private long lastUserSpeechDetectedTime = 0L;
    @kotlin.jvm.Volatile()
    private volatile long lastAssistantActivityTime = 0L;
    private long lastPlaybackEndTime = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.audio.VoiceBargeInDetector voiceBargeInDetector = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.ArrayDeque<byte[]> bargeInAudioBuffer = null;
    @kotlin.jvm.Volatile()
    private volatile boolean hasSpeechInCurrentUtterance = false;
    private boolean hasSignalledUtteranceEnd = false;
    private int consecutiveVoicedFrames = 0;
    private int totalVoicedFramesInCurrentUtterance = 0;
    private float ambientNoiseFloor = 0.03F;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job thinkingTimeoutJob;
    private boolean isPendingBackgroundTransition = false;
    @kotlin.jvm.Volatile()
    private volatile boolean suppressAudioUntilTurnComplete = false;
    @kotlin.jvm.Volatile()
    private volatile boolean smartClipboardHandledCurrentTurn = false;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job smartClipboardJob;
    @kotlin.jvm.Volatile()
    private volatile boolean isExecutingTool = false;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.background.JarvisConversationService.WipingByteArrayOutputStream currentUtteranceAudioStream = null;
    @kotlin.jvm.Volatile()
    private volatile boolean isCurrentTurnOwnerVoiceVerified = false;
    @kotlin.jvm.Volatile()
    private volatile long ownerVerificationGeneration = 0L;
    @kotlin.jvm.Volatile()
    private volatile boolean speakerMatchRequestedForTurn = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object speakerEmbeddingLock = null;
    @org.jetbrains.annotations.Nullable()
    private float[] speakerEmbeddingForTurn;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object speakerInputLock = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<byte[]> speakerPendingInputAudio = null;
    private int speakerPendingInputBytes = 0;
    @kotlin.jvm.Volatile()
    private volatile boolean speakerGateActiveForTurn = false;
    private boolean speakerContextPrepared = false;
    private boolean speakerContextSent = false;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String speakerPendingContext;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.NotNull()
    private volatile com.jarvis.assistant.audio.SpeakerProfileData speakerProfileData;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.String pendingWakeSpeakerContext;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object ownerGatedAudioLock = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<byte[]> ownerGatedAudio = null;
    private int ownerGatedAudioBytes = 0;
    private boolean ownerGatedAudioOverflow = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object ownerInputAudioLock = null;
    private int ownerInputAudioSentBytes = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.ArrayDeque<byte[]> preSpeechRingBuffer = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentLinkedQueue<byte[]> preConnectAudioQueue = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object preConnectAudioLock = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.String lastCompletedTaskSummary;
    @kotlin.jvm.Volatile()
    private volatile long lastVerifiedCompletionAt = 0L;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.String lastOpenedWebUrl;
    @kotlin.jvm.Volatile()
    private volatile long lastOpenedWebTime = 0L;
    @kotlin.jvm.Volatile()
    private volatile boolean isAutonomousTaskRunning = false;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.NotNull()
    private volatile java.lang.String autonomousTaskGoal = "";
    @kotlin.jvm.Volatile()
    private volatile boolean bulkEndOfListVerified = false;
    @kotlin.jvm.Volatile()
    private volatile int bulkNoProgressScrollCount = 0;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.automation.agent.ScreenSignature lastBulkScreenSignature;
    @kotlin.jvm.Volatile()
    private volatile int autonomousStepCount = 0;
    @kotlin.jvm.Volatile()
    private volatile int autonomousContinuationAttempts = 0;
    @kotlin.jvm.Volatile()
    private volatile boolean autonomousWaitingForUser = false;
    @kotlin.jvm.Volatile()
    private volatile boolean autoResumeAwaitingResponse = false;
    @kotlin.jvm.Volatile()
    private volatile boolean isAutonomousContinuationTurn = false;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Object autonomousAudioLock = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<byte[]> autonomousAudioBuffer = null;
    private int autonomousAudioBufferBytes = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> autonomousSpokenFingerprints = null;
    private int autonomousSpokenUpdateCount = 0;
    @kotlin.jvm.Volatile()
    private volatile boolean lastResponseTimedOut = false;
    @kotlin.jvm.Volatile()
    private volatile boolean isGoogleFlowCreationTask = false;
    @kotlin.jvm.Volatile()
    private volatile boolean flowPromptVerified = false;
    @kotlin.jvm.Volatile()
    private volatile boolean flowGenerationVerified = false;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.NotNull()
    private volatile java.lang.String lastVerifiedFlowPrompt = "";
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job autonomousLoopJob;
    private final int MAX_AUTONOMOUS_STEPS = 25;
    private final float VAD_MIN_THRESHOLD = 0.05F;
    private final float VAD_NOISE_MULTIPLIER = 2.0F;
    private final int VAD_START_FRAMES = 5;
    private final int VAD_MIN_UTTERANCE_FRAMES = 10;
    @kotlin.jvm.Volatile()
    private volatile boolean autonomousHardStop = false;
    @kotlin.jvm.Volatile()
    private volatile int consecutiveToolFailures = 0;
    private final int MAX_CONSECUTIVE_FAILURES = 4;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastToolSignature = "";
    private int sameToolRepeatCount = 0;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.sync.Mutex toolExecutionMutex = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.CopyOnWriteArrayList<kotlinx.coroutines.Job> activeToolJobs = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job activeToolJob;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentLinkedQueue<com.jarvis.assistant.background.JarvisConversationService.PendingToolCall> pendingToolCalls = null;
    @org.jetbrains.annotations.Nullable()
    private org.vosk.android.SpeechService voskSpeechService;
    @org.jetbrains.annotations.Nullable()
    private android.os.PowerManager.WakeLock wakeLock;
    @org.jetbrains.annotations.Nullable()
    private android.net.wifi.WifiManager.WifiLock wifiLock;
    private long standbyActivatedTime = 0L;
    private int wakeListenErrorCount = 0;
    private boolean pendingStandbyAfterReply = false;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job standbyAfterReplyJob;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.Long pendingWakeActivationId;
    @org.jetbrains.annotations.NotNull()
    private final com.jarvis.assistant.voice.VoiceConversationCoordinator voiceConversationCoordinator = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.Long activeVoiceActivationId;
    @org.jetbrains.annotations.Nullable()
    private com.jarvis.assistant.audio.HeadsetAudioRouter headsetAudioRouter;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastHandledCommandText = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastHandledAssistantCommand = "";
    @kotlin.jvm.Volatile()
    private volatile boolean hasExecutedCommandInCurrentTurn = false;
    @kotlin.jvm.Volatile()
    private volatile long lastCommandExecutionTime = 0L;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile com.jarvis.assistant.automation.command.JarvisCommand pendingGenericCommand;
    @org.jetbrains.annotations.NotNull()
    private final org.vosk.android.RecognitionListener voskListener = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Object currentFocusRequest;
    @org.jetbrains.annotations.NotNull()
    public static final com.jarvis.assistant.background.JarvisConversationService.Companion Companion = null;
    
    public JarvisConversationService() {
        super();
    }
    
    private final boolean isCurrentConversation(long generation) {
        return false;
    }
    
    private final com.jarvis.assistant.data.preferences.AppPreferences getPreferences() {
        return null;
    }
    
    private final boolean isInstagramBulkTask() {
        return false;
    }
    
    private final long automationToolTimeoutMs() {
        return 0L;
    }
    
    private final int autonomousTaskStepLimit() {
        return 0;
    }
    
    private final java.lang.String expectedPackageForTask(java.lang.String goal) {
        return null;
    }
    
    private final boolean isExplicitContinuationUtterance(java.lang.String text) {
        return false;
    }
    
    /**
     * Do not block an authorized task merely because the model phrased an update as a question.
     */
    private final boolean assistantNeedsUserDecision(java.lang.String response) {
        return false;
    }
    
    /**
     * Keeps automatic task narration useful and prevents duplicate spoken blockers/statuses.
     */
    private final void rememberAutonomousSpokenUpdate(java.lang.String text) {
    }
    
    private final boolean shouldSpeakAutonomousUpdate(java.lang.String text, boolean isFinalResult) {
        return false;
    }
    
    private final java.lang.String autonomousSpeechFingerprint(java.lang.String text) {
        return null;
    }
    
    private final boolean areSimilarAutonomousUpdates(java.lang.String first, java.lang.String second) {
        return false;
    }
    
    private final void setConversationState(com.jarvis.assistant.data.model.ConversationState state) {
    }
    
    private final java.lang.String mergeCurrentUserTranscript(java.lang.String incomingText) {
        return null;
    }
    
    private final void recordPersonaAddressing(java.lang.String text) {
    }
    
    private final boolean requiresPersonaHandoff(java.lang.String text) {
        return false;
    }
    
    private final boolean requestPersonaSwitch(com.jarvis.assistant.ai.AssistantPersona target, java.lang.String userText) {
        return false;
    }
    
    private final void schedulePersonaSessionRestart(boolean ownerVoiceVerified) {
    }
    
    /**
     * Immediately aborts all running and pending tool executions, resetting the automation loop.
     */
    public final void cancelAllActiveTools() {
    }
    
    /**
     * Real-time video and audio are concurrent input modalities in Gemini Live.
     */
    public final boolean canSendVideoFrame() {
        return false;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    /**
     * Foreground service types HOPE may use right now. Camera and location are added only when their
     * permission is granted, because Android 14 throws a SecurityException for a type without it.
     */
    private final int foregroundTypes(boolean includeProjection, boolean includeCameraAndLocation) {
        return 0;
    }
    
    private final boolean ensureMicrophoneForegroundService() {
        return false;
    }
    
    public final boolean elevateToMediaProjection() {
        return false;
    }
    
    public final void demoteFromMediaProjection() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final java.lang.Object generateCurrentSystemPrompt(kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    private final synchronized void beginActiveConversation(boolean wakeTriggered) {
    }
    
    private final void beginVoiceBargeIn(java.util.List<byte[]> initialAudio, long now, boolean headsetConnected) {
    }
    
    private final void clearBargeInAudioBuffer() {
    }
    
    /**
     * Executes a tool call from Gemini. Called both from the direct onToolCall path
     * (when owner is already verified) and from processPendingToolCalls (after verification completes).
     */
    private final void handleToolCallExecution(java.lang.String callId, java.lang.String name, org.json.JSONObject args) {
    }
    
    private final java.lang.Object verifyTaskCompletionLocally(java.lang.String goal, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> $completion) {
        return null;
    }
    
    private final java.lang.Object executeSerializedTaskMutation(java.lang.String name, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> operation, kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final boolean isFlowCreationIntent(java.lang.String text) {
        return false;
    }
    
    private final java.lang.Object waitForWebDestination(com.jarvis.assistant.vision.VisualTaskOrchestrator orchestrator, java.lang.String expectedUrl, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> $completion) {
        return null;
    }
    
    private final boolean isStopCommand(java.lang.String text) {
        return false;
    }
    
    /**
     * Processes all queued tool calls after speaker verification completes.
     * If [verified] is true, each queued tool call is executed via handleToolCallExecution.
     * If [verified] is false, each queued tool call gets an "access denied" error response.
     */
    private final void processPendingToolCalls(boolean verified) {
    }
    
    private final boolean holdOwnerGatedAudio(byte[] pcmData) {
        return false;
    }
    
    private final boolean authorizeOwnerVoiceTurn(java.lang.Long expectedGeneration) {
        return false;
    }
    
    private final void flushVerifiedOwnerInputAudio(byte[] currentChunk, boolean chunkBufferedInUtterance) {
    }
    
    private final void flushVerifiedOwnerInputAudioLocked(byte[] currentChunk, boolean chunkBufferedInUtterance) {
    }
    
    private final void resetOwnerInputAudioPosition() {
    }
    
    private final void sendMicAudioChunk(byte[] pcmData) {
    }
    
    private final void sendMicAudioChunkDirect(byte[] pcmData) {
    }
    
    private final void resetSpeakerInputGate(java.util.List<byte[]> initialAudio) {
    }
    
    private final boolean isSpeakerContextPrepared() {
        return false;
    }
    
    private final void flushSpeakerGatedAudioIfReady() {
    }
    
    private final void releaseOwnerGatedAudio() {
    }
    
    private final void discardOwnerGatedAudio() {
    }
    
    private final void checkAndExecuteCommand(java.lang.String userSpeech) {
    }
    
    /**
     * Surfaces a short confirmation or cancellation in the chat/event UI.
     */
    private final void announce(java.lang.String message) {
    }
    
    /**
     * Dual-Path Execution Engine:
     * When user speech parsing doesn't trigger a command due to background noise or slight transcription variances,
     * Gemini Live's natural language comprehension reliably recognizes the user's intent and speaks the standardized
     * action phrase (e.g., "Opening vercel.com in browser", "Searching for techno gamers on google", "Playing Tadipaar on YouTube",
     * "Sending WhatsApp message to Rahul: hello", "Calling Mom").
     *
     * This handler parses those standardized phrases and executes them immediately.
     * Guarded by [hasExecutedCommandInCurrentTurn] to prevent duplicate execution in the same turn.
     */
    private final void checkAssistantTextForCommands(java.lang.String assistantText) {
    }
    
    private final void executeDetectedCommand(com.jarvis.assistant.automation.command.JarvisCommand command, java.lang.String source) {
    }
    
    private final void handleSmartClipboardRequest(com.jarvis.assistant.clipboard.SmartClipboardRequest request) {
    }
    
    private final java.lang.Object analyzeRequestedClipboard(com.jarvis.assistant.JarvisApp app, com.jarvis.assistant.clipboard.ClipboardContent content, com.jarvis.assistant.clipboard.SmartClipboardRequest request, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void speakSmartClipboard(java.lang.String text) {
    }
    
    private final void finalizeTurn() {
    }
    
    @kotlin.jvm.Synchronized()
    private final synchronized void stopActiveConversation() {
    }
    
    private final void startInactivityTimer() {
    }
    
    private final void scheduleStandbyAfterReply() {
    }
    
    private final void enterStandby() {
    }
    
    private final void exitStandbyListening() {
    }
    
    private final void startWakeListening() {
    }
    
    private final void scheduleWakeListenerRestart(boolean retryAfterError) {
    }
    
    private final void failStandbyListening(java.lang.String message) {
    }
    
    private final void checkVoskHypothesis(java.lang.String hypothesisJson) {
    }
    
    private final void sendSpeakerAddressingContext(com.jarvis.assistant.audio.SpeakerMatch match, long generation, boolean allowDisabled) {
    }
    
    private final void cacheSpeakerEmbedding(float[] vector, long generation) {
    }
    
    private final void clearSpeakerEmbedding() {
    }
    
    private final java.lang.String createSpeakerAddressingContext(com.jarvis.assistant.audio.SpeakerMatch match) {
        return null;
    }
    
    private final void requestAudioDuckFocus() {
    }
    
    private final void abandonAudioDuckFocus() {
    }
    
    private final void onWakeWordDetected() {
    }
    
    private final void vibrateBriefly() {
    }
    
    private final void fullStop() {
    }
    
    private final void acquireWakeLock() {
    }
    
    private final void releaseWakeLock() {
    }
    
    private final void releaseWifiLock() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    private final boolean isExplicitStandbyCommand(java.lang.String text) {
        return false;
    }
    
    private final com.jarvis.assistant.voice.VoiceClipboardResult copyExplicitTextToClipboard(java.lang.String text) {
        return null;
    }
    
    /**
     * Order-independent argument signature (identical calls arrive with JSON keys in different order).
     */
    private final java.lang.String normalizedArgsSignature(org.json.JSONObject args) {
        return null;
    }
    
    /**
     * Whole-word/phrase match (so "stop" does not match "stopped").
     */
    private final boolean containsPhrase(java.lang.String text, java.lang.String phrase) {
        return false;
    }
    
    private final void minimizeToHomeScreen() {
    }
    
    private final boolean isPhoneCallActive() {
        return false;
    }
    
    @java.lang.Override()
    public void onTaskRemoved(@org.jetbrains.annotations.Nullable()
    android.content.Intent rootIntent) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent) {
        return null;
    }
    
    private final void createChannel() {
    }
    
    private final void updateNotification() {
    }
    
    private final android.app.Notification buildNotification() {
        return null;
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001cJ\u000e\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020\u0015J\u0006\u0010J\u001a\u00020 J\u0006\u0010K\u001a\u00020 J\u0006\u0010L\u001a\u00020 J\u0006\u0010N\u001a\u00020\u0015J\u0006\u0010O\u001a\u00020 J\u0016\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u0010\u0010U\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\u0012H\u0002J\u000e\u0010W\u001a\u00020 2\u0006\u0010X\u001a\u00020YJ\u0006\u0010Z\u001a\u00020 J\u0006\u0010[\u001a\u00020\u0015J\u000e\u0010\\\u001a\u00020 2\u0006\u0010]\u001a\u00020^J\u000e\u0010_\u001a\u00020 2\u0006\u0010`\u001a\u00020\u0005J\u0006\u0010a\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0014\u0010\'\u001a\b\u0012\u0004\u0012\u00020(0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0018R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0018R\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0018R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0018R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0018R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0018R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050B\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020 0@X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020 0B\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010DR\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0018\u00a8\u0006b"}, d2 = {"Lcom/jarvis/assistant/background/JarvisConversationService$Companion;", "", "<init>", "()V", "ACTION_START_CONVERSATION", "", "ACTION_STOP_ALL", "ACTION_ENTER_STANDBY", "CHANNEL_ID", "NOTIFICATION_ID", "", "FOLLOW_UP_WINDOW_MS", "", "FOLLOW_UP_GRACE_MS", "STANDBY_COOLDOWN_MS", "MAX_SPEAKER_PENDING_AUDIO_BYTES", "PERSONA_CHOICE_TIMEOUT_MS", "activeInstance", "Lcom/jarvis/assistant/background/JarvisConversationService;", "_isSessionOn", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isSessionOn", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isStandby", "isStandby", "_liveError", "Lcom/jarvis/assistant/background/JarvisLiveError;", "liveError", "getLiveError", "clearLiveError", "", "setLiveError", "error", "_conversationState", "Lcom/jarvis/assistant/data/model/ConversationState;", "conversationState", "getConversationState", "_voiceAssistantState", "Lcom/jarvis/assistant/data/model/HopeAssistantState;", "voiceAssistantState", "getVoiceAssistantState", "_connectionStatus", "connectionStatus", "getConnectionStatus", "_audioLevel", "", "audioLevel", "getAudioLevel", "_audioFrequency", "Lcom/jarvis/assistant/audio/AudioFrequencyData;", "audioFrequency", "getAudioFrequency", "_liveUserTranscript", "liveUserTranscript", "getLiveUserTranscript", "_liveAssistantResponse", "liveAssistantResponse", "getLiveAssistantResponse", "_activePersonaName", "activePersonaName", "getActivePersonaName", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "_wakeEvents", "wakeEvents", "getWakeEvents", "setMicMuted", "muted", "interruptPlayback", "interruptLivePlaybackOnly", "restartSession", "isScreenSharing", "elevateToMediaProjection", "demoteFromMediaProjection", "startScreenCapture", "projection", "Landroid/media/projection/MediaProjection;", "metrics", "Landroid/util/DisplayMetrics;", "liveWebSocketReady", "instance", "sendImmediateVideoFrame", "jpegBytes", "", "stopScreenCapture", "isServiceRunning", "stopForLicense", "context", "Landroid/content/Context;", "sendTextMessage", "text", "cancelActiveTaskFromOverlay", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isSessionOn() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isStandby() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.background.JarvisLiveError> getLiveError() {
            return null;
        }
        
        public final void clearLiveError() {
        }
        
        public final void setLiveError(@org.jetbrains.annotations.NotNull()
        com.jarvis.assistant.background.JarvisLiveError error) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.data.model.ConversationState> getConversationState() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.data.model.HopeAssistantState> getVoiceAssistantState() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getConnectionStatus() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.Float> getAudioLevel() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<com.jarvis.assistant.audio.AudioFrequencyData> getAudioFrequency() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getLiveUserTranscript() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getLiveAssistantResponse() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getActivePersonaName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.SharedFlow<java.lang.String> getEvents() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.SharedFlow<kotlin.Unit> getWakeEvents() {
            return null;
        }
        
        public final void setMicMuted(boolean muted) {
        }
        
        public final void interruptPlayback() {
        }
        
        public final void interruptLivePlaybackOnly() {
        }
        
        public final void restartSession() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isScreenSharing() {
            return null;
        }
        
        public final boolean elevateToMediaProjection() {
            return false;
        }
        
        public final void demoteFromMediaProjection() {
        }
        
        public final boolean startScreenCapture(@org.jetbrains.annotations.NotNull()
        android.media.projection.MediaProjection projection, @org.jetbrains.annotations.NotNull()
        android.util.DisplayMetrics metrics) {
            return false;
        }
        
        private final boolean liveWebSocketReady(com.jarvis.assistant.background.JarvisConversationService instance) {
            return false;
        }
        
        public final void sendImmediateVideoFrame(@org.jetbrains.annotations.NotNull()
        byte[] jpegBytes) {
        }
        
        public final void stopScreenCapture() {
        }
        
        /**
         * True while a foreground instance of this service exists in any mode.
         */
        public final boolean isServiceRunning() {
            return false;
        }
        
        public final void stopForLicense(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
        }
        
        public final void sendTextMessage(@org.jetbrains.annotations.NotNull()
        java.lang.String text) {
        }
        
        public final void cancelActiveTaskFromOverlay() {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2 = {"Lcom/jarvis/assistant/background/JarvisConversationService$PendingToolCall;", "", "callId", "", "name", "args", "Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getCallId", "()Ljava/lang/String;", "getName", "getArgs", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class PendingToolCall {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String callId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        @org.jetbrains.annotations.NotNull()
        private final org.json.JSONObject args = null;
        
        public PendingToolCall(@org.jetbrains.annotations.NotNull()
        java.lang.String callId, @org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        org.json.JSONObject args) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCallId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final org.json.JSONObject getArgs() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final org.json.JSONObject component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jarvis.assistant.background.JarvisConversationService.PendingToolCall copy(@org.jetbrains.annotations.NotNull()
        java.lang.String callId, @org.jetbrains.annotations.NotNull()
        java.lang.String name, @org.jetbrains.annotations.NotNull()
        org.json.JSONObject args) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"}, d2 = {"Lcom/jarvis/assistant/background/JarvisConversationService$WipingByteArrayOutputStream;", "Ljava/io/ByteArrayOutputStream;", "<init>", "()V", "reset", "", "app_debug"})
    static final class WipingByteArrayOutputStream extends java.io.ByteArrayOutputStream {
        
        public WipingByteArrayOutputStream() {
            super();
        }
        
        @java.lang.Override()
        @kotlin.jvm.Synchronized()
        public synchronized void reset() {
        }
    }
}