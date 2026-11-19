package d1;

import android.util.Log;
import module.tv.TvStore;
import o1.x;
import u0.i;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static void a(int i2) {
        if (d.f1611i != i2) {
            d.f1611i = i2;
            j(6, i2);
        }
    }

    public static void b(int i2) {
        if (d.f1607e != i2) {
            d.f1607e = i2;
            j(2, i2);
        }
    }

    public static void c(int i2) {
        if (d.f1609g != i2) {
            d.f1609g = i2;
            j(4, i2);
        }
    }

    public static void d(int i2) {
        if (d.f1608f != i2) {
            d.f1608f = i2;
            j(3, i2);
            e.f1614a.c();
        }
    }

    public static void e(int i2) {
        if (d.f1606d != i2) {
            d.f1606d = i2;
            j(1, i2);
        }
    }

    public static void f(int i2) {
        if (d.f1603a == i2) {
            return;
        }
        Log.e("tv", ">>>>>>>>>>>>>>    moduleId: " + i2);
        d.f1603a = i2;
        d.f1604b.b();
        if (i2 == 1) {
            d.f1604b = new a();
        } else if (i2 == 2) {
            d.f1604b = new b();
        } else if (i2 != 3) {
            d.f1604b = new g.a();
        } else {
            d.f1604b = new c();
        }
        d.f1604b.a();
    }

    public static void g(int i2) {
        if (d.f1610h != i2) {
            d.f1610h = i2;
            j(5, i2);
        }
    }

    public static void h(int i2) {
        h hVarX2;
        if (d.f1605c != i2) {
            d.f1605c = i2;
            j(0, i2);
            e.f1614a.c();
            if (m1.a.f13560e && (hVarX2 = h.X2()) != null) {
                hVarX2.U2(TvStore.TYPE.ordinal(), i2);
            }
            u0.d.m0(a.b.f29q, !g.f.s() && i2 > 0);
            u0.d.N3(39, i2 == 0 ? 0 : 1, a.b.f29q);
        }
    }

    public static void i(y.b bVar) {
        x xVarL2;
        if (bVar == null || d.f1605c <= 0 || (xVarL2 = i.l3().L2()) == null) {
            return;
        }
        xVarL2.E(bVar, 39, 1, a.b.f29q);
    }

    public static void j(int i2, int... iArr) {
        h hVarX2 = h.X2();
        if (hVarX2 != null) {
            hVarX2.H0(i2, iArr, null, null);
        }
    }
}
