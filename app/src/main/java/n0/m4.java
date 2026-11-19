package n0;

/* JADX INFO: loaded from: classes2.dex */
public class m4 extends y.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static m4 f16530b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d4 f16531a = null;

    public static synchronized m4 L2() {
        if (f16530b == null) {
            f16530b = new m4();
        }
        return f16530b;
    }

    public d4 K2() {
        return this.f16531a;
    }

    @Override // y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public void M2(d4 d4Var) {
        this.f16531a = d4Var;
    }

    @Override // y.c
    public void P0(y.b bVar, int i2) {
        if (bVar != null && i2 >= 0 && i2 < 100 && k4.f16511e[i2] != null) {
            o1.x.o(k4.f16512f, bVar, i2);
        }
    }

    @Override // y.c
    public void Y1(y.b bVar, int i2, int i3) {
        d4 d4Var;
        if (bVar != null && i2 >= 0 && i2 < 100) {
            o1.x[] xVarArr = k4.f16511e;
            if (xVarArr[i2] == null) {
                synchronized (this) {
                    if (xVarArr[i2] == null) {
                        xVarArr[i2] = k4.f16512f;
                    }
                }
            }
            o1.x.k(k4.f16512f, bVar, i2);
            if (i3 == 0 || i2 >= 80 || (d4Var = this.f16531a) == null) {
                return;
            }
            d4Var.Y1(bVar, i2, i3);
        }
    }

    @Override // y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        d4 d4Var;
        if (i2 < 1000 || (d4Var = this.f16531a) == null) {
            return;
        }
        d4Var.Z0(i2, iArr, fArr, strArr);
    }
}
