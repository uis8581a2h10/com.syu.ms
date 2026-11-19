package e;

import android.media.AudioSystem;
import android.util.SparseArray;
import app.App;
import base.Configure;
import java.util.LinkedList;
import java.util.regex.Pattern;
import o1.j0;
import o1.s0;
import o1.u;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f1667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f1669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f1670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f1671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f1672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f1673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Pattern f1674i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Runnable f1678m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static SparseArray<LinkedList<String>> f1679n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f1680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static e.a f1681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f1682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Runnable f1683r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f1666a = Configure.Property.AUDIO_FOCUS_TIMEOUT.d(120);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f1675j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Runnable f1676k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f1677l = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1684a = false;

        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = h0.c.G == 1;
            if (this.f1684a != z2) {
                this.f1684a = z2;
                if (z2 || f.f1670e <= 1) {
                    return;
                }
                f.f1670e = 2;
            }
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            synchronized (f.class) {
                int iH = f.h(AudioSystem.isStreamActive(3, 0) || AudioSystem.isStreamActive(4, 0) || AudioSystem.isStreamActive(5, 0) || AudioSystem.isStreamActive(2, 0) || AudioSystem.isStreamActive(1, 0) || AudioSystem.isStreamActive(0, 0) || AudioSystem.isStreamActive(8, 0));
                if (f.f1677l != iH) {
                    f.f1677l = iH;
                }
                if (iH == 0) {
                    if (y0.f.P0 != 0) {
                        y0.f.P0 = 0;
                        y0.f.Q0 = 0;
                        y0.f.R0 = 0;
                        u0.d.I3(111, y0.f.Q0);
                        y0.g.f18108w.c();
                        y0.g.f18105t.c();
                        y0.g.f18106u.c();
                        y0.h.M();
                    }
                } else if (y0.f.P0 == 0) {
                    y0.f.P0 = 1;
                    y0.g.f18108w.c();
                    y0.h.M();
                }
                if (y0.f.Q0 != 0) {
                    int i2 = f.f1667b;
                    if (i2 > 0) {
                        f.f1667b = i2 - 1;
                    }
                    int i3 = f.f1672g;
                    if (i3 > 0) {
                        f.f1672g = i3 - 1;
                    }
                    if (f.f1667b <= 0 && f.f1672g <= 0) {
                        y0.f.Q0 = f.b.f1877d.f1880c.e() ? 1 : 0;
                        y0.g.f18105t.c();
                        y0.h.M();
                        if (f.f1675j) {
                            f.f1675j = false;
                        }
                    }
                }
                if (y0.f.R0 != 0) {
                    int i4 = f.f1668c;
                    if (i4 > 0) {
                        f.f1668c = i4 - 1;
                    }
                    int i5 = f.f1673h;
                    if (i5 > 0) {
                        f.f1673h = i5 - 1;
                    }
                    if (f.f1668c <= 0 && f.f1673h <= 0) {
                        y0.f.R0 = f.b.f1877d.f1880c.f() ? 1 : 0;
                        y0.g.f18106u.c();
                        y0.h.M();
                    }
                }
                if (y0.f.T0 != 0) {
                    int i6 = f.f1670e;
                    if (i6 > 0) {
                        f.f1670e = i6 - 1;
                    }
                    int i7 = f.f1671f;
                    if (i7 > 0) {
                        f.f1671f = i7 - 1;
                    }
                    if (f.f1670e <= 0 && f.f1671f <= 0) {
                        y0.f.T0 = f.b.f1877d.f1880c.g() ? 1 : 0;
                        y0.g.f18096k.c(Integer.valueOf(y0.f.T0));
                        y0.h.M();
                    }
                }
                int i8 = f.f1669d;
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    f.f1669d = i9;
                    if (i9 <= 0 && u0.b.n4 == 1) {
                        u0.b.n4 = 0;
                        y0.h.M();
                    }
                }
            }
        }
    }

    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            f.d();
            if (f.f1682q == 5) {
                u.u();
                u.f("com.syu.screen.cali");
                f.p(f.f1683r);
                int unused = f.f1682q = 0;
                int unused2 = f.f1680o = 0;
            }
        }
    }

    static {
        b bVar = new b();
        f1678m = bVar;
        f1679n = null;
        g(bVar);
        f1679n = new SparseArray<>();
        f1680o = 0;
        f1681p = new e.a(0, 0, 0);
        f1682q = 0;
        f1683r = new c();
    }

    public static /* synthetic */ int d() {
        int i2 = f1682q;
        f1682q = i2 + 1;
        return i2;
    }

    public static void g(Runnable runnable) {
        j0.f16910j.c(runnable);
    }

    public static int h(boolean z2) {
        int i2 = f1667b;
        int i3 = f1666a;
        boolean z3 = i2 == i3 || f1672g == i3;
        boolean z4 = f1670e == i3 || f1671f == i3;
        boolean z5 = f1668c == i3 || f1673h == i3;
        if (z2) {
            return 1;
        }
        int i4 = (z3 || z5 || z4) ? 1 : 0;
        f.c cVar = f.b.f1877d.f1880c;
        if (i4 == 0 && cVar != null && (cVar.e() || cVar.g() || cVar.f())) {
            return 1;
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(int i2) {
        int i3;
        if ((i2 == 1) == true) {
            i3 = f1666a;
        } else {
            i3 = f1673h > 1 ? 1 : 0;
        }
        f1672g = i3;
        boolean zE = f.b.f1877d.f1880c.e();
        y0.f.Q0 = zE ? 1 : 0;
        u0.d.I3(111, zE ? 1 : 0);
        y0.g.f18105t.c();
        y0.h.M();
    }

    public static void j(int i2) {
        f1673h = i2 == 1 ? f1666a : 1;
        y0.f.R0 = f.b.f1877d.f1880c.f() ? 1 : 0;
        y0.g.f18106u.c();
        y0.h.M();
    }

    public static void k(int i2) {
        boolean z2 = i2 == 1;
        f1671f = z2 ? f1666a : 1;
        if (z2) {
            y0.f.T0 = f.b.f1877d.f1880c.g() ? 1 : 0;
            y0.g.f18096k.c(Integer.valueOf(y0.f.T0));
            y0.h.M();
        }
    }

    public static void l() {
        h0.d.f2524b.a(f1676k, 1);
    }

    public static boolean m() {
        return f1671f > 0;
    }

    public static boolean n(String str) {
        Pattern pattern;
        if (f1674i == null) {
            try {
                String strC = q1.a.c(App.c().getAssets().open("app_category/voice_app.txt"));
                if (strC != null && !strC.isEmpty()) {
                    f1674i = Pattern.compile(strC);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return s0.j(u0.b.O1, str) || ((pattern = f1674i) != null && pattern.matcher(str).find());
    }

    public static void o() {
    }

    public static void p(Runnable runnable) {
        j0.f16910j.d(runnable);
    }

    public static void q(int i2, float f2, float f3) {
        int i3 = (int) f2;
        int i4 = (int) f3;
        f1681p.a(i2, i3, i4);
        e.f1662e.c(f1681p);
        if (i2 == 0) {
            g1.d.a();
        }
        u0.d.I3(77, i2, i3, i4);
        if (u0.b.i4) {
            if (i2 == 0) {
                f1680o++;
            } else {
                f1680o = 0;
            }
            int i5 = f1680o;
            if (i5 >= 5) {
                f1680o = 5;
            } else if (i5 <= 0) {
                f1680o = 0;
            }
            if (f1680o >= 5) {
                f1682q = 0;
                g(f1683r);
            } else {
                p(f1683r);
                f1682q = 0;
            }
        }
    }
}
