package m0;

import base.Configure;
import k0.tt;
import n0.d4;
import n0.k4;
import o1.h0;

/* JADX INFO: loaded from: classes2.dex */
public class e extends base.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static e f13230h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f13231g;

    public e() {
        this.f342f.n("CanUp-TRAN");
        this.f342f.f16996d = Configure.Property.MODULE_DEBUG_PREFIX.c("can", false);
        P2("CanUp-TRAN");
    }

    public static synchronized e Z2() {
        if (f13230h == null) {
            f13230h = new e();
        }
        return f13230h;
    }

    @Override // y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        a aVar = this.f13231g;
        if (aVar != null) {
            return aVar.M1(i2, iArr, fArr, strArr);
        }
        return null;
    }

    @Override // base.b
    public void N2(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 >= 0 && i2 < 1000) {
            try {
                X2(i2, iArr, fArr, strArr);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (i2 != 1000) {
            return;
        }
        int iD = d.d();
        if (iD == 0) {
            iD = 12;
        }
        if (iD == 12) {
            l0.v vVar = new l0.v();
            l0.z.f13181a = vVar;
            l0.z.f13184d = true;
            if (tt.a3().g3()) {
                d4 d4Var = k4.f16510d;
                if (d4Var != null) {
                    d4Var.J3(vVar, 38400);
                }
            } else {
                z.k.s(103, 0, 150, 0);
            }
        }
        d.c(iD);
        if (iD == 0) {
            this.f342f.r(101, 0);
        } else {
            o1.u.w();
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
    }

    public final void X2(int i2, int[] iArr, float[] fArr, String[] strArr) {
        a aVar = this.f13231g;
        if (aVar != null) {
            aVar.Z0(i2, iArr, fArr, strArr);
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
        if (i2 >= 100) {
            if (i2 != 100) {
                return;
            }
            this.f342f.G(bVar, i2, b.f13212a);
        } else {
            a aVar = this.f13231g;
            if (aVar != null) {
                aVar.Y1(bVar, i2, i3);
            }
        }
    }

    public a Y2() {
        return this.f13231g;
    }

    public void a3(a aVar) {
        this.f13231g = aVar;
    }
}
