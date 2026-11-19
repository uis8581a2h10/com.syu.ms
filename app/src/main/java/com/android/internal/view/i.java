package com.android.internal.view;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes.dex */
public class i implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1283a;

    public static class a extends c.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static a f1284h = new a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static int f1285i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f1288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f1289d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f1290e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ExtractedText f1291f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1292g;

        public static a N2() {
            a aVar;
            synchronized (a.class) {
                aVar = f1284h;
                if (aVar != null) {
                    f1284h = null;
                    aVar.f1287b = false;
                } else {
                    aVar = new a();
                }
                int i2 = f1285i;
                f1285i = i2 + 1;
                aVar.f1286a = i2;
            }
            return aVar;
        }

        @Override // com.android.internal.view.c
        public void B0(ExtractedText extractedText, int i2) {
            synchronized (this) {
                if (i2 == this.f1286a) {
                    this.f1291f = extractedText;
                    this.f1287b = true;
                    notifyAll();
                } else {
                    Log.i("InputConnectionWrapper.ICC", "Got out-of-sequence callback " + i2 + " (expected " + this.f1286a + ") in setExtractedText, ignoring.");
                }
            }
        }

        @Override // com.android.internal.view.c
        public void E(CharSequence charSequence, int i2) {
            synchronized (this) {
                if (i2 == this.f1286a) {
                    this.f1289d = charSequence;
                    this.f1287b = true;
                    notifyAll();
                } else {
                    Log.i("InputConnectionWrapper.ICC", "Got out-of-sequence callback " + i2 + " (expected " + this.f1286a + ") in setTextAfterCursor, ignoring.");
                }
            }
        }

        public final void M2() {
            synchronized (a.class) {
                if (f1284h == null) {
                    this.f1289d = null;
                    this.f1288c = null;
                    this.f1291f = null;
                    f1284h = this;
                }
            }
        }

        public void O2() {
            long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
            while (!this.f1287b) {
                long jUptimeMillis2 = jUptimeMillis - SystemClock.uptimeMillis();
                if (jUptimeMillis2 <= 0) {
                    Log.w("InputConnectionWrapper.ICC", "Timed out waiting on IInputContextCallback");
                    return;
                }
                try {
                    wait(jUptimeMillis2);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // com.android.internal.view.c
        public void f1(CharSequence charSequence, int i2) {
            synchronized (this) {
                if (i2 == this.f1286a) {
                    this.f1288c = charSequence;
                    this.f1287b = true;
                    notifyAll();
                } else {
                    Log.i("InputConnectionWrapper.ICC", "Got out-of-sequence callback " + i2 + " (expected " + this.f1286a + ") in setTextBeforeCursor, ignoring.");
                }
            }
        }

        @Override // com.android.internal.view.c
        public void p1(CharSequence charSequence, int i2) {
            synchronized (this) {
                if (i2 == this.f1286a) {
                    this.f1290e = charSequence;
                    this.f1287b = true;
                    notifyAll();
                } else {
                    Log.i("InputConnectionWrapper.ICC", "Got out-of-sequence callback " + i2 + " (expected " + this.f1286a + ") in setSelectedText, ignoring.");
                }
            }
        }

        @Override // com.android.internal.view.c
        public void x1(int i2, int i3) {
            synchronized (this) {
                if (i3 == this.f1286a) {
                    this.f1292g = i2;
                    this.f1287b = true;
                    notifyAll();
                } else {
                    Log.i("InputConnectionWrapper.ICC", "Got out-of-sequence callback " + i3 + " (expected " + this.f1286a + ") in setCursorCapsMode, ignoring.");
                }
            }
        }
    }

    public i(b bVar) {
        this.f1283a = bVar;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        try {
            this.f1283a.beginBatchEdit();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i2) {
        try {
            this.f1283a.clearMetaKeyStates(i2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        try {
            this.f1283a.commitCompletion(completionInfo);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        try {
            this.f1283a.commitCorrection(correctionInfo);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i2) {
        try {
            this.f1283a.commitText(charSequence, i2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i2, int i3) {
        try {
            this.f1283a.deleteSurroundingText(i2, i3);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        try {
            this.f1283a.endBatchEdit();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        try {
            this.f1283a.finishComposingText();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i2) {
        int i3;
        try {
            a aVarN2 = a.N2();
            this.f1283a.getCursorCapsMode(i2, aVarN2.f1286a, aVarN2);
            synchronized (aVarN2) {
                aVarN2.O2();
                i3 = aVarN2.f1287b ? aVarN2.f1292g : 0;
            }
            aVarN2.M2();
            return i3;
        } catch (RemoteException unused) {
            return 0;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
        ExtractedText extractedText;
        try {
            a aVarN2 = a.N2();
            this.f1283a.getExtractedText(extractedTextRequest, i2, aVarN2.f1286a, aVarN2);
            synchronized (aVarN2) {
                aVarN2.O2();
                extractedText = aVarN2.f1287b ? aVarN2.f1291f : null;
            }
            aVarN2.M2();
            return extractedText;
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i2) {
        CharSequence charSequence;
        try {
            a aVarN2 = a.N2();
            this.f1283a.getSelectedText(i2, aVarN2.f1286a, aVarN2);
            synchronized (aVarN2) {
                aVarN2.O2();
                charSequence = aVarN2.f1287b ? aVarN2.f1290e : null;
            }
            aVarN2.M2();
            return charSequence;
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i2, int i3) {
        CharSequence charSequence;
        try {
            a aVarN2 = a.N2();
            this.f1283a.getTextAfterCursor(i2, i3, aVarN2.f1286a, aVarN2);
            synchronized (aVarN2) {
                aVarN2.O2();
                charSequence = aVarN2.f1287b ? aVarN2.f1289d : null;
            }
            aVarN2.M2();
            return charSequence;
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i2, int i3) {
        CharSequence charSequence;
        try {
            a aVarN2 = a.N2();
            this.f1283a.getTextBeforeCursor(i2, i3, aVarN2.f1286a, aVarN2);
            synchronized (aVarN2) {
                aVarN2.O2();
                charSequence = aVarN2.f1287b ? aVarN2.f1288c : null;
            }
            aVarN2.M2();
            return charSequence;
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i2) {
        try {
            this.f1283a.performContextMenuAction(i2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i2) {
        try {
            this.f1283a.performEditorAction(i2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        try {
            this.f1283a.performPrivateCommand(str, bundle);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z2) {
        try {
            this.f1283a.reportFullscreenMode(z2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        try {
            this.f1283a.sendKeyEvent(keyEvent);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i2, int i3) {
        try {
            this.f1283a.setComposingRegion(i2, i3);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i2) {
        try {
            this.f1283a.setComposingText(charSequence, i2);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i2, int i3) {
        try {
            this.f1283a.setSelection(i2, i3);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
