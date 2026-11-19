package a1;

import android.util.Log;
import android.util.SparseIntArray;
import java.util.Arrays;
import o1.h0;
import o1.s0;
import y.f;
import z.k;

/* JADX INFO: loaded from: classes2.dex */
public class e extends base.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static e f127g;

    public e() {
        this.f342f.n("Steer-TRAN");
        P2("STEER");
    }

    public static synchronized e X2() {
        if (f127g == null) {
            f127g = new e();
        }
        return f127g;
    }

    @Override // y.c
    public f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (!Y2(iArr, 1) || iArr[0] < 0 || iArr[0] >= 50) {
                return null;
            }
            return new f(b.f117c[iArr[0]]);
        }
        if (i2 == 1 && Y2(iArr, 1) && iArr[0] >= 0 && iArr[0] < 6) {
            return new f(b.f118d[iArr[0]]);
        }
        return null;
    }

    @Override // base.b
    public void N2(int i2, int[] iArr, float[] fArr, String[] strArr) {
        Log.e("Steer", "cmdCode: " + i2 + " ints: " + Arrays.toString(iArr));
        switch (i2) {
            case 0:
                if (Y2(iArr, 1)) {
                    c.g(iArr[0]);
                }
                break;
            case 1:
                if (Y2(iArr, 1)) {
                    b.f116b.c(iArr[0], b.f119e);
                }
                break;
            case 2:
                if (Y2(iArr, 1)) {
                    b.f116b.l(iArr[0]);
                }
                break;
            case 3:
                b.f116b.clear();
                break;
            case 4:
                b.f116b.save();
                break;
            case 5:
                if (Y2(iArr, 1)) {
                    b.f116b.f(iArr[0]);
                }
                break;
            case 6:
                if (Y2(iArr, 2)) {
                    b.f116b.h(iArr[0], iArr[1]);
                }
                break;
            case 7:
                if (Y2(iArr, 2)) {
                    b.f116b.e(iArr[0], iArr[1], b.f119e);
                }
                break;
            case 10:
                if (Y2(iArr, 2)) {
                    b.f116b.j(iArr[0], iArr[1]);
                }
                break;
            case 11:
                if (Y2(iArr, 3)) {
                    b.f116b.i(iArr[0], iArr[1], iArr[2]);
                }
                break;
            case 12:
                if (s0.h(iArr, 0)) {
                    if (iArr[0] == 0) {
                        k.s(197, 0);
                    } else if (iArr[0] == 1) {
                        d dVar = b.f116b;
                        if (dVar instanceof a) {
                            ((a) dVar).r();
                        }
                    }
                }
                break;
            case 13:
                if (s0.h(iArr, 1)) {
                    b.f116b.g(iArr[0], iArr[1]);
                }
                break;
        }
    }

    @Override // base.b
    public void O2(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    @Override // y.c
    public void P0(y.b bVar, int i2) {
        if (bVar == null) {
            return;
        }
        this.f342f.p(bVar, i2);
    }

    @Override // base.b
    public void Q2(h0 h0Var) {
        d dVar = b.f116b;
        if (dVar instanceof a) {
            ((a) dVar).I();
        }
    }

    @Override // base.b, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (bVar == null) {
            return;
        }
        this.f342f.m(bVar, i2);
        if (i3 == 0) {
            return;
        }
        if (i2 == 0) {
            this.f342f.G(bVar, i2, b.f120f);
            return;
        }
        if (i2 == 1) {
            for (int i4 = 0; i4 < 50; i4++) {
                this.f342f.G(bVar, i2, i4, b.f117c[i4]);
            }
            return;
        }
        if (i2 == 2) {
            this.f342f.G(bVar, i2, b.f119e);
            return;
        }
        if (i2 == 3) {
            for (int i5 = 0; i5 < 6; i5++) {
                this.f342f.G(bVar, i2, i5, b.f118d[i5]);
            }
            return;
        }
        if (i2 == 4) {
            this.f342f.G(bVar, i2, b.f121g);
            return;
        }
        if (i2 == 5) {
            this.f342f.G(bVar, i2, b.f122h);
            return;
        }
        if (i2 != 13) {
            return;
        }
        d dVar = b.f116b;
        if (dVar instanceof a) {
            SparseIntArray sparseIntArrayG = ((a) dVar).G();
            for (int i6 = 0; i6 < sparseIntArrayG.size(); i6++) {
                this.f342f.G(bVar, i2, sparseIntArrayG.keyAt(i6), sparseIntArrayG.valueAt(i6));
            }
        }
    }

    public final boolean Y2(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }
}
