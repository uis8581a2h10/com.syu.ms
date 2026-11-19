package n0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import chip.Chip;
import java.util.Iterator;
import k0.pt;
import k0.st;

/* JADX INFO: loaded from: classes2.dex */
public class l4 {
    public static void a(Runnable runnable) {
        o1.j0.f16910j.c(runnable);
    }

    public static synchronized void b(int i2, boolean z2) {
        int iE = e(i2);
        if (!z2) {
            i2 = iE;
        }
        k4.f16507a = SystemProperties.getInt("ro.fyt.uiid", 1);
        if (k4.f16508b != i2) {
            k4.f16508b = i2;
            d4 d4VarK2 = m4.L2().K2();
            if (d4VarK2 != null) {
                d4VarK2.C3();
            }
            d4 d4VarC3 = d4.c3(i2);
            m4.L2().M2(d4VarC3);
            if (d4VarC3 != null) {
                d4VarC3.j3();
            }
            k4.f16510d = d4VarC3;
        }
        y0.h.o0(a.i.k("ro.fyt.subwoof_enable", y0.f.X0));
    }

    public static int c() {
        int i2 = k4.f16508b;
        if (i2 == 4) {
            return 4;
        }
        if (i2 == 5) {
            return 6;
        }
        if (i2 == 6) {
            return 2;
        }
        if (i2 == 8) {
            return 7;
        }
        if (i2 == 13) {
            return 1;
        }
        if (i2 == 15) {
            return 3;
        }
        if (i2 != 30) {
            return i2 != 60 ? 0 : 6;
        }
        return 5;
    }

    public static String d() {
        return ((Chip) g.e.f2290a).y();
    }

    public static int e(int i2) {
        String str = SystemProperties.get("ro.build.fytmanufacturer", i2 + ProxyProperties.LOCAL_EXCL_LIST);
        if (TextUtils.isEmpty(str)) {
            str = i2 + ProxyProperties.LOCAL_EXCL_LIST;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    public static boolean f(int i2) {
        return k4.f16508b == i2;
    }

    public static int g() {
        return (!o1.q0.v() && SystemProperties.getInt("ro.fyt.touch_poweron", e.b.f1629b) == 0) ? 0 : 1;
    }

    public static void h() {
        k4.f16510d.x3();
        Iterator<Runnable> it = z.a.F.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        z.a.F.clear();
        m1.a.f13558c = true;
        if (pt.f9204g0 >= 0) {
            Log.e("CAN", "============>>>> DataCanbus.sCanbusIdTemp : " + pt.f9204g0);
            st.K(pt.f9204g0);
        }
        m1.c.n();
    }

    public static void i(Runnable runnable) {
        o1.j0.f16910j.d(runnable);
    }

    public static void j() {
        System.arraycopy(k4.f16515i, 0, u0.a.f17288h, 0, 20);
        int i2 = y0.f.f18026a;
        if (i2 != 1) {
            if (i2 == 2) {
                System.arraycopy(k4.f16516j, 0, y0.d.f18010a, 0, 20);
                System.arraycopy(k4.f16517k, 0, y0.d.f18012c, 0, 20);
                System.arraycopy(k4.f16518l, 0, y0.d.f18011b, 0, 20);
                return;
            } else if (i2 != 5) {
                return;
            }
        }
        System.arraycopy(k4.f16518l, 0, y0.b.f17947b, 0, 20);
    }

    public static void k() {
        System.arraycopy(u0.a.f17288h, 0, k4.f16515i, 0, 20);
        int i2 = y0.f.f18026a;
        if (i2 != 1) {
            if (i2 == 2) {
                System.arraycopy(y0.d.f18010a, 0, k4.f16516j, 0, 20);
                System.arraycopy(y0.d.f18012c, 0, k4.f16517k, 0, 20);
                System.arraycopy(y0.d.f18011b, 0, k4.f16518l, 0, 20);
                return;
            } else if (i2 != 5) {
                return;
            }
        }
        System.arraycopy(y0.b.f17947b, 0, k4.f16518l, 0, 20);
    }

    public static void l(int i2, int i3) {
        if (i2 < 0 || i2 >= 10) {
            return;
        }
        m1.c.o(i2 + 4, i3);
    }
}
