package n0;

import android.bluetooth.BluetoothClass;
import android.graphics.Paint;
import android.hardware.Camera;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.LinkCapabilities;
import android.net.ProxyProperties;
import android.net.wifi.WifiEnterpriseConfig;
import android.os.Process;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import app.App;
import base.Configure;
import chip.Chip;
import com.syu.jni.ToolsJni;
import com.syu.ms.R;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import k0.nt;
import k0.pt;
import k0.qt;
import k0.st;
import module.bt.CmdBtSG9832;
import module.sound.AudioDevice;
import module.sound.C2313;
import module.sound.C32107;
import module.sound.C32107S;
import module.sound.C3702;
import module.sound.C7604;
import module.sound.C7738;
import module.sound.C7738NOR7870;
import module.sound.C7738NOR7870TDM;
import module.sound.C7739;
import module.sound.C7739_48;
import module.sound.C8288;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import plugins.BusKtv;

/* JADX INFO: loaded from: classes2.dex */
public class d4 extends y.c.a implements Runnable, f1.o.c {
    public static HashMap<String, String> A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f16396x = a.f.B() + "/app/customer_config.properties";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static SparseArray<Class<? extends d4>> f16397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f16398z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o1.h0 f16403e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f16408j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f16411m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f16399a = new int[36];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z.b f16400b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z.b f16401c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16402d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16404f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16405g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f16406h = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f16407i = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16409k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16410l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16412n = 50;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16413o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16414p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16415q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Runnable f16416r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o1.s f16417s = new q();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f16418t = new u();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f16419u = new v();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f16420v = new w();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f16421w = new k();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16422a = false;

        /* JADX INFO: renamed from: n0.d4$a$a, reason: collision with other inner class name */
        public class RunnableC0083a implements Runnable {
            public RunnableC0083a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d4.this.B3(aVar.f16422a);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = u0.b.f17315f == 1 && u0.b.q4 == 1;
            Log.e("AA", "===========>>>  DataMain.sMcuOn : " + u0.b.f17315f + " DataMain.sSleepWakeup : " + u0.b.q4);
            if (this.f16422a != z2) {
                this.f16422a = z2;
                o1.j.c(new RunnableC0083a(), this.f16422a ? 200L : 0L);
                if (this.f16422a) {
                    return;
                }
                d4 d4Var = d4.this;
                if (d4Var.f16410l) {
                    d4Var.f16410l = false;
                }
            }
        }
    }

    public class b implements c.g.a {
        public b() {
        }

        @Override // c.g.a
        public boolean a() {
            u0.d.I3(60, 9);
            return true;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[3];
            iArr[0] = 1;
            iArr[1] = 0;
            int i2 = u0.b.r4;
            iArr[2] = (i2 == 5 || i2 == 9) ? 119 : 118;
            z.k.s(iArr);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ToolsJni.cmd_251_Normal_Io_Set(d4.this.h3(), ((h0.c.f2492e || h0.c.E == 5) ? 1 : 0) ^ 1);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16428a = -1;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f16430a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f16431b;

            public a(int i2, boolean z2) {
                this.f16430a = i2;
                this.f16431b = z2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iH3 = d4.this.h3();
                Log.e("AA", "============  gpio : " + iH3 + " flag : " + this.f16430a + " DataBt.sPhoneState: " + h0.c.E);
                ToolsJni.cmd_251_Normal_Io_Set(iH3, this.f16430a);
                if (this.f16431b) {
                    h0.e.J(4, false);
                }
            }
        }

        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = (h0.c.f2492e || h0.c.E == 5 || h0.c.U == 1) ? 1 : 0;
            int i2 = !z2;
            if (this.f16428a != i2) {
                if (z2 != 0) {
                    h0.e.J(4, true);
                }
                o1.l.a().postDelayed(new a(i2, z2), z2 != 0 ? 200 : 0);
                this.f16428a = i2;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.k.a().removeCallbacks(this);
            if (new File("/dev/BT_serial").exists()) {
                d4.this.F3("/dev/BT_serial", 9600);
            } else {
                o1.k.a().postDelayed(this, 500L);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.k.a().removeCallbacks(this);
            if (new File("/dev/ttyS0.tmp").exists()) {
                z.k.h("/dev/ttyS0");
            } else {
                o1.k.a().postDelayed(this, 500L);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.k().l(0, "DVD Load Error", "DVD serial port cannot be used ！！", Paint.Align.CENTER, 30, -65536, 60, 2147483392);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.a.f18159n.d(z.a.f18149d, z.a.f18170y);
            z.a.f18170y = null;
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16437a;

        public j(String str) {
            this.f16437a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.k().l(0, "Plugin Device Load Error", "Plugin serial port " + this.f16437a + " was used ！！", Paint.Align.CENTER, 30, -65536, 60, 2147483392);
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16439a = 0;

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.e.e() != g.e.e()) {
                l4.i(this);
                return;
            }
            int i2 = this.f16439a + 1;
            this.f16439a = i2;
            if (i2 >= 2) {
                this.f16439a = 0;
                d4 d4Var = d4.this;
                g.g gVar = g.e.f2290a;
                d4Var.f16413o = gVar instanceof Chip ? ((Chip) gVar).l() : 0;
                u0.d.c0(d4.this.f16413o);
                Log.e("AA", "===========>>>  isAutoFanCtrl : " + d4.this.f16409k + " cpuTemp : " + d4.this.f16413o);
                d4 d4Var2 = d4.this;
                if (d4Var2.f16409k && u0.b.f17315f == 1) {
                    if (!d4Var2.R3()) {
                        d4 d4Var3 = d4.this;
                        int i3 = d4Var3.f16413o;
                        int[] iArr = d4Var3.f16408j;
                        if (i3 < iArr[1]) {
                            if (i3 < iArr[0]) {
                                d4Var3.f3(false);
                                return;
                            }
                            return;
                        }
                    }
                    d4.this.f3(true);
                }
            }
        }
    }

    public class l extends c.e {
        public l() {
        }

        @Override // c.e
        public boolean e(int i2) {
            if (u0.b.f17342o != 1) {
                u0.d.I3(133, i2);
            }
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class m implements o1.o {
        public m() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != -3) {
                return false;
            }
            int[] iArr2 = u0.b.f17361w == 0 ? u0.b.Y2 : u0.b.Z2;
            int length = iArr2 == null ? 0 : iArr2.length;
            if (length == 0) {
                return true;
            }
            int iC = ((o1.n0.c(iArr2, u0.b.K) + length) - 1) % length;
            if (u0.b.f17327j == 1 && iArr2[0] == 0) {
                u0.d.N(0);
                return true;
            }
            int iA = o1.o0.a(iArr2[iC], 0, u0.b.Q);
            if (iA == 0) {
                u0.d.N(1);
                a.i.a0(200L);
                u0.d.V(o1.o0.a(iArr2[length - 1], 0, u0.b.Q));
            } else {
                u0.d.V(iA);
            }
            return true;
        }
    }

    public class n extends c.e {
        public n() {
        }

        @Override // c.e
        public boolean e(int i2) {
            z.k.s(227, -56, 2, 1, 1);
            Log.v("zed", "CAR_DJ_RZC_HONDA_15_18Aodesai_TaiE = KEYCODE_CUSTOME_1  111111111");
            return false;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class o extends c.e {
        public o() {
        }

        @Override // c.e
        public boolean e(int i2) {
            z.k.s(227, -56, 2, 1, 0);
            Log.v("zed", "CAR_DJ_RZC_HONDA_15_18Aodesai_TaiE = KEYCODE_CUSTOME_2  222222222");
            return false;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16445a;

        public p(String str) {
            this.f16445a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f.k().l(0, "Canbus Device Load Error", "Canbus serial port:" + this.f16445a + " was used ！！", Paint.Align.CENTER, 30, -65536, 60, 2147483392);
        }
    }

    public class q implements o1.s {
        public q() {
        }

        @Override // o1.s
        public void R(boolean z2) {
            if (z2) {
                a.i.C("com.dofun.dofunweather.main");
                a.i.C("com.dofun.variety");
            }
        }
    }

    public class r implements o1.o {
        public r() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            c.f.e().c(3);
            return false;
        }
    }

    public class s implements o1.o {
        public s() {
        }

        @Override // o1.o
        public boolean a(int i2, int[] iArr, float[] fArr, String[] strArr, Object obj) {
            if (i2 != 0) {
                return false;
            }
            c.f.e().c(558);
            return false;
        }
    }

    public class t extends c.e {
        public t() {
        }

        @Override // c.e
        public boolean e(int i2) {
            Log.e("TXZ", "========>>>Home keyCode : " + i2);
            u0.d.I3(133, i2);
            return true;
        }

        @Override // c.e
        public boolean f(int i2, int i3) {
            return false;
        }
    }

    public class u implements Runnable {
        public u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (st.v()) {
                return;
            }
            if (u0.b.f17361w == 1) {
                st.B0(1049, new int[]{11, 64}, null, null);
            } else {
                st.B0(1049, new int[]{11, 0}, null, null);
            }
        }
    }

    public class v implements Runnable {
        public v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1) {
                if (g.e.a() == 11 || g.e.a() == 12 || g.e.a() == 13) {
                    SystemProperties.set("persist.fyt.right.check", "0");
                }
            }
        }
    }

    public class w implements Runnable {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f16454a;

            public a(int i2) {
                this.f16454a = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.i.g(this.f16454a);
            }
        }

        public w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.i iVarL3;
            int i2 = u0.b.f17361w;
            int iM3 = u0.i.l3().m3();
            if (iM3 == 2) {
                i2 = 1;
            } else if (iM3 == 1) {
                i2 = 0;
            }
            if (!g.e.m()) {
                o1.j.c(new a(i2), 600L);
            }
            if (App.c().g() && iM3 == 0 && (iVarL3 = u0.i.l3()) != null) {
                iVarL3.U3(u0.b.f17361w == 1);
            }
        }
    }

    public class x implements Runnable {
        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o1.l.a().removeCallbacks(this);
            if (!o1.s0.o("syu.imageic.inited", "0").equals("1")) {
                o1.l.a().postDelayed(this, 500L);
            } else if (a.i.n("com.syu.fourcamera2")) {
                b.d.d(true, "com.syu.fourcamera2", "com.syu.fourcamera");
                o1.u.C0("com.syu.fourcamera", "com.syu.fourcamera2");
            }
        }
    }

    static {
        f16397y = null;
        SparseArray<Class<? extends d4>> sparseArray = new SparseArray<>();
        f16397y = sparseArray;
        sparseArray.put(0, n0.a.class);
        f16397y.put(1, n0.a.class);
        f16397y.put(2, n0.b.class);
        f16397y.put(3, n0.c.class);
        f16397y.put(4, n0.d.class);
        f16397y.put(5, n0.e.class);
        f16397y.put(6, n0.f.class);
        f16397y.put(7, n0.g.class);
        f16397y.put(8, n0.h.class);
        f16397y.put(9, n0.i.class);
        f16397y.put(10, n0.j.class);
        f16397y.put(11, n0.k.class);
        f16397y.put(12, n0.l.class);
        f16397y.put(13, n0.m.class);
        f16397y.put(14, n0.n.class);
        f16397y.put(15, n0.o.class);
        f16397y.put(16, n0.p.class);
        f16397y.put(17, n0.q.class);
        f16397y.put(18, n0.r.class);
        f16397y.put(19, n0.s.class);
        f16397y.put(20, n0.t.class);
        f16397y.put(21, n0.u.class);
        f16397y.put(22, n0.v.class);
        f16397y.put(23, n0.w.class);
        f16397y.put(24, n0.x.class);
        f16397y.put(25, y.class);
        f16397y.put(26, z.class);
        f16397y.put(27, a0.class);
        f16397y.put(28, b0.class);
        f16397y.put(29, c0.class);
        f16397y.put(30, d0.class);
        f16397y.put(31, e0.class);
        f16397y.put(32, f0.class);
        f16397y.put(33, g0.class);
        f16397y.put(34, h0.class);
        f16397y.put(35, i0.class);
        f16397y.put(36, j0.class);
        f16397y.put(37, k0.class);
        f16397y.put(38, l0.class);
        f16397y.put(39, m0.class);
        f16397y.put(40, n0.class);
        f16397y.put(41, o0.class);
        f16397y.put(42, p0.class);
        f16397y.put(43, q0.class);
        f16397y.put(44, r0.class);
        f16397y.put(45, s0.class);
        f16397y.put(46, t0.class);
        f16397y.put(47, u0.class);
        f16397y.put(48, v0.class);
        f16397y.put(49, w0.class);
        f16397y.put(50, x0.class);
        f16397y.put(51, y0.class);
        f16397y.put(52, z0.class);
        f16397y.put(53, a1.class);
        f16397y.put(54, b1.class);
        f16397y.put(55, c1.class);
        f16397y.put(56, d1.class);
        f16397y.put(57, e1.class);
        f16397y.put(58, f1.class);
        f16397y.put(59, g1.class);
        f16397y.put(60, h1.class);
        f16397y.put(61, i1.class);
        f16397y.put(62, j1.class);
        f16397y.put(63, k1.class);
        f16397y.put(64, l1.class);
        f16397y.put(65, m1.class);
        f16397y.put(66, n1.class);
        f16397y.put(67, o1.class);
        f16397y.put(68, p1.class);
        f16397y.put(69, q1.class);
        f16397y.put(70, r1.class);
        f16397y.put(71, s1.class);
        f16397y.put(72, t1.class);
        f16397y.put(73, u1.class);
        f16397y.put(74, v1.class);
        f16397y.put(75, w1.class);
        f16397y.put(76, x1.class);
        f16397y.put(77, y1.class);
        f16397y.put(78, z1.class);
        f16397y.put(79, a2.class);
        f16397y.put(80, b2.class);
        f16397y.put(81, c2.class);
        f16397y.put(82, d2.class);
        f16397y.put(83, e2.class);
        f16397y.put(84, f2.class);
        f16397y.put(85, g2.class);
        f16397y.put(86, h2.class);
        f16397y.put(87, i2.class);
        f16397y.put(88, j2.class);
        f16397y.put(89, k2.class);
        f16397y.put(90, l2.class);
        f16397y.put(91, m2.class);
        f16397y.put(92, n2.class);
        f16397y.put(93, o2.class);
        f16397y.put(94, p2.class);
        f16397y.put(95, q2.class);
        f16397y.put(96, r2.class);
        f16397y.put(97, s2.class);
        f16397y.put(98, t2.class);
        f16397y.put(99, u2.class);
        f16397y.put(100, v2.class);
        f16397y.put(102, e4.class);
        f16397y.put(103, f4.class);
        f16397y.put(104, g4.class);
        f16397y.put(105, h4.class);
        f16397y.put(107, i4.class);
        f16397y.put(108, j4.class);
        f16397y.put(110, w2.class);
        f16397y.put(111, x2.class);
        f16397y.put(112, y2.class);
        f16397y.put(113, z2.class);
        f16397y.put(114, a3.class);
        f16397y.put(115, b3.class);
        f16397y.put(116, c3.class);
        f16397y.put(118, d3.class);
        f16397y.put(119, e3.class);
        f16397y.put(121, f3.class);
        f16397y.put(122, g3.class);
        f16397y.put(123, h3.class);
        f16397y.put(124, i3.class);
        f16397y.put(125, j3.class);
        f16397y.put(126, k3.class);
        f16397y.put(127, l3.class);
        f16397y.put(128, m3.class);
        f16397y.put(129, n3.class);
        f16397y.put(130, o3.class);
        f16397y.put(131, p3.class);
        f16397y.put(132, q3.class);
        f16397y.put(133, r3.class);
        f16397y.put(134, s3.class);
        f16397y.put(135, t3.class);
        f16397y.put(136, u3.class);
        f16397y.put(137, v3.class);
        f16397y.put(138, w3.class);
        f16397y.put(139, x3.class);
        f16397y.put(140, y3.class);
        f16397y.put(141, z3.class);
        f16397y.put(142, a4.class);
        f16397y.put(143, b4.class);
        f16397y.put(144, c4.class);
        f16398z = false;
        A = null;
    }

    public d4() {
        String strH;
        int[] iArr;
        this.f16408j = null;
        D3();
        o1.h0 h0Var = new o1.h0("customer_" + k4.f16508b);
        this.f16403e = h0Var;
        int[] iArrI = h0Var.i(1015);
        boolean z2 = iArrI != null && iArrI.length == 2;
        int[] iArrC = this.f16408j;
        if (iArrC == null) {
            g.g gVar = g.e.f2290a;
            if (gVar instanceof Chip) {
                iArrC = ((Chip) gVar).C();
            }
        }
        if (!z2 && iArrC != null) {
            iArrI = iArrC;
        }
        this.f16408j = iArrI;
        o1.d<String, o1.s> dVar = a.b.f17f;
        dVar.h("com.dofun.dofunweather.main", this.f16417s);
        dVar.h("com.dofun.variety", this.f16417s);
        int iH = this.f16403e.h(1014, this.f16414p);
        int iH2 = this.f16403e.h(Process.VPN_UID, this.f16415q);
        int[] iArr2 = this.f16408j;
        this.f16411m = new int[]{iH, iH2, iArr2[0], iArr2[1]};
        if (!z2 && (strH = Configure.Property.FAN_CFG.h(ProxyProperties.LOCAL_EXCL_LIST)) != null && !strH.isEmpty()) {
            int[] iArrE = o1.s0.E(strH);
            Log.e("AA", "===========>>> CustomerBase fan config : " + strH + " values : " + Arrays.toString(iArrE) + " sCustomerId: " + k4.f16508b);
            if (iArrE != null) {
                int i2 = 0;
                while (true) {
                    iArr = this.f16411m;
                    if (i2 >= iArr.length || i2 >= iArrE.length) {
                        break;
                    }
                    if (iArrE[i2] >= 0) {
                        iArr[i2] = iArrE[i2];
                    }
                    i2++;
                }
                e3(iArr[0] == 1);
                if (this.f16411m[1] == 0) {
                    this.f16403e.q(Process.VPN_UID, 0);
                    this.f16403e.e(Process.VPN_UID);
                }
                int[] iArr3 = this.f16411m;
                M3(iArr3[2], iArr3[3]);
            }
        }
        int iD = Configure.Property.POWER_KEY_EVENT.d(0);
        if (iD == 1) {
            o1.v vVar = e.c.H;
            vVar.b();
            vVar.a(new r(), -500);
            vVar.a(e.a.f(), 2000);
        } else if (iD == 2) {
            o1.v vVar2 = e.c.H;
            vVar2.b();
            vVar2.a(e.a.g(), -500);
            vVar2.a(e.a.f(), 2000);
        } else if (iD == 3) {
            o1.v vVar3 = e.c.H;
            vVar3.b();
            vVar3.a(new s(), -500);
            vVar3.a(e.a.f(), 2000);
        }
        boolean zL = o1.s0.l("persist.fyt.ui.txz", false);
        Log.e("TXZ", "========>>> isTxz: " + zL);
        if (zL) {
            t tVar = new t();
            c.f.e().k(3, tVar);
            c.f.e().k(BluetoothClass.Device.PHONE_ISDN, tVar);
        }
    }

    public static d4 c3(int i2) {
        try {
            return f16397y.get(i2, n0.a.class).newInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean A3(int i2) {
        return false;
    }

    public void B3(boolean z2) {
        Log.e("AA", "===========>>> onRunning running : " + z2);
        if (z2) {
            t3();
        } else {
            ((Chip) g.e.f2290a).p(false);
        }
    }

    public void C3() {
        u0.c.f17381m.d(this.f16419u);
        qt.f9700a.d(this);
        u0.c.f17371c.d(this.f16416r);
        u0.c.f17376h.d(this.f16416r);
        o1.y yVar = u0.c.f17394z;
        yVar.d(this.f16420v);
        yVar.d(this.f16418t);
    }

    public void D3() {
    }

    public void E3(int i2, int[] iArr) {
        this.f16403e.r(i2, iArr);
    }

    public void F3(String str, int i2) {
        o1.e0 e0Var = z.a.f18149d;
        e0Var.c(str);
        e0Var.g(i2);
        e0Var.e(false);
        o1.f0 f0Var = z.a.f18159n;
        f0Var.setName("RDA-Reader");
        h0.e.H(1);
        z.e eVar = new z.e();
        z.a.f18170y = eVar;
        z.k.a(str, f0Var, e0Var, eVar, i2);
        if (!m1.a.f13558c) {
            z.a.F.add(new i());
        } else {
            f0Var.d(e0Var, z.a.f18170y);
            z.a.f18170y = null;
        }
    }

    public void G3(int i2) {
        if (A3(i2)) {
        }
        switch (i2) {
            case 24:
            case 47:
            case 67:
            case 76:
                l4.j();
                break;
            case 175:
            case 65858:
            case 65860:
            case 131394:
            case 131396:
            case 131403:
            case 131405:
                int i3 = y0.f.f18026a;
                if (i3 == 1) {
                    System.arraycopy(this.f16399a, 0, y0.b.f17949d, 1, 36);
                } else if (i3 == 2) {
                    System.arraycopy(this.f16399a, 0, y0.d.f18021l, 1, 36);
                    y0.d.q();
                }
                y0.h.M();
                break;
            case 317:
            case 348:
            case 442:
            case 65853:
            case 65884:
            case 131389:
            case 131420:
            case 196925:
            case 196956:
            case 262461:
            case 262492:
            case 327997:
            case 328028:
            case 393533:
            case 459069:
            case 459100:
            case 524605:
            case 524636:
            case 590172:
            case 655708:
            case 721244:
            case 786780:
                if (g.e.g() == 1) {
                    y0.h.V(1);
                }
                break;
            case 418:
                AudioDevice audioDeviceW = AudioDevice.W();
                if (audioDeviceW != null && (audioDeviceW instanceof C32107)) {
                    C32107.z1 = 17;
                    C32107.A1 = 5;
                    audioDeviceW.l(y0.f.E);
                    break;
                }
                break;
        }
    }

    public void H3(AudioDevice audioDevice) {
        boolean zJ;
        if (this.f16404f == 8 && (zJ = o1.s0.j(o1.s0.o("ro.fyt.realplatform", "818L"), "818L")) && (audioDevice instanceof C2313)) {
            audioDevice.S0(zJ);
        }
        String strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
        if (audioDevice instanceof C7739) {
            if ("1".equals(strO) || "8".equals(strO)) {
                C7739.CHANNEL channel = C7739.CHANNEL.IN1;
                audioDevice.L0(2, channel.f15915a);
                audioDevice.L0(3, channel.f15915a);
                return;
            } else {
                if ("0".equals(strO)) {
                    C7739.CHANNEL channel2 = C7739.CHANNEL.IN1;
                    audioDevice.L0(2, channel2.f15915a);
                    audioDevice.L0(3, channel2.f15915a);
                    audioDevice.P0(true);
                    audioDevice.O0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C7739_48) {
            if ("1".equals(strO) || "8".equals(strO) || this.f16404f == 14) {
                C7739_48.CHANNEL channel3 = C7739_48.CHANNEL.IN1;
                audioDevice.L0(2, channel3.f16018a);
                audioDevice.L0(3, channel3.f16018a);
                return;
            } else {
                if ("0".equals(strO) || this.f16404f == 14) {
                    C7739_48.CHANNEL channel4 = C7739_48.CHANNEL.IN1;
                    audioDevice.L0(2, channel4.f16018a);
                    audioDevice.L0(3, channel4.f16018a);
                    audioDevice.P0(true);
                    audioDevice.O0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C7738NOR7870TDM) {
            if ("1".equals(strO)) {
                C7738NOR7870TDM.CHANNEL channel5 = C7738NOR7870TDM.CHANNEL.IN1;
                audioDevice.L0(2, channel5.f15776a);
                audioDevice.L0(3, channel5.f15776a);
                return;
            } else {
                if ("0".equals(strO)) {
                    C7738NOR7870TDM.CHANNEL channel6 = C7738NOR7870TDM.CHANNEL.IN1;
                    audioDevice.L0(2, channel6.f15776a);
                    audioDevice.L0(3, channel6.f15776a);
                    audioDevice.P0(true);
                    audioDevice.O0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C7738NOR7870) {
            if ("1".equals(strO)) {
                C7738NOR7870.CHANNEL channel7 = C7738NOR7870.CHANNEL.IN1;
                audioDevice.L0(2, channel7.f15725a);
                audioDevice.L0(3, channel7.f15725a);
                return;
            } else {
                if ("0".equals(strO)) {
                    C7738NOR7870.CHANNEL channel8 = C7738NOR7870.CHANNEL.IN1;
                    audioDevice.L0(2, channel8.f15725a);
                    audioDevice.L0(3, channel8.f15725a);
                    audioDevice.P0(true);
                    audioDevice.O0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C7738) {
            if ("1".equals(strO)) {
                C7738.CHANNEL channel9 = C7738.CHANNEL.IN1;
                audioDevice.L0(2, channel9.f15623a);
                audioDevice.L0(3, channel9.f15623a);
                return;
            } else {
                if ("0".equals(strO)) {
                    C7738.CHANNEL channel10 = C7738.CHANNEL.IN1;
                    audioDevice.L0(2, channel10.f15623a);
                    audioDevice.L0(3, channel10.f15623a);
                    audioDevice.P0(true);
                    audioDevice.O0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C32107S) {
            if (o1.s0.j(strO, "4") || o1.s0.j(strO, "6") || o1.s0.j(strO, "7")) {
                C32107S.CHANNEL channel11 = C32107S.CHANNEL.DVD;
                audioDevice.L0(2, channel11.f15326a);
                audioDevice.L0(3, channel11.f15326a);
                return;
            }
            return;
        }
        if (audioDevice instanceof C32107) {
            if (o1.s0.j(strO, "4") || o1.s0.j(strO, "6") || o1.s0.j(strO, "7")) {
                audioDevice.L0(6, C32107.CHANNEL.DVD.f15227a);
                C32107.CHANNEL channel12 = C32107.CHANNEL.TV;
                audioDevice.L0(2, channel12.f15227a);
                audioDevice.L0(3, channel12.f15227a);
            }
            if (Configure.Property.CUSTOMER_PLATFORM.h(ProxyProperties.LOCAL_EXCL_LIST).equals("HDMI-RV")) {
                ((C32107) audioDevice).X1(true);
                return;
            }
            return;
        }
        if (audioDevice instanceof module.sound.a) {
            if (!strO.equals("0")) {
                audioDevice.L0(2, 5);
                return;
            } else {
                if (g.e.a() == 9) {
                    Log.e("soundMute1", "========>>>  setAudioChannel 7862");
                    audioDevice.L0(2, 12);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C8288) {
            if (g.e.a() == 8) {
                audioDevice.L0(2, C8288.CHANNLE.PHONE.f16116a);
                audioDevice.L0(3, C8288.CHANNLE.GUSB.f16116a);
                return;
            }
            return;
        }
        if (audioDevice instanceof C2313) {
            if (g.f.n(12)) {
                g3(true);
                audioDevice.S0(false);
                return;
            } else {
                if (g.f.f(9)) {
                    g3(true);
                    audioDevice.S0(true);
                    return;
                }
                return;
            }
        }
        if (audioDevice instanceof C7604) {
            if ("7".equals(strO)) {
                C7604.CHANNEL channel13 = C7604.CHANNEL.IN4;
                audioDevice.L0(2, channel13.f15481a);
                audioDevice.L0(3, channel13.f15481a);
                return;
            }
            return;
        }
        if (audioDevice instanceof C3702) {
            g3(true);
            u0.b.Y3 = true;
            if (g.f.f(9)) {
                audioDevice.L0(5, C3702.CHANNEL.D_DIFF.f15444a);
            }
        }
    }

    public void I3(e1.c cVar) {
        if (g.e.a() != 5 || !(cVar instanceof e1.e)) {
            if (g.e.j(70) && (cVar instanceof e1.e)) {
                cVar.v(5, 3);
                if (Configure.Property.S869_AUX_IN_BACK.b(false)) {
                    cVar.v(2, 1);
                    return;
                }
                return;
            }
            return;
        }
        cVar.v(0, 0);
        cVar.v(1, 1);
        cVar.v(2, 2);
        cVar.v(3, 5);
        cVar.v(4, 3);
        cVar.v(5, 4);
        cVar.v(6, 2);
        cVar.v(7, 3);
        cVar.v(8, 4);
        cVar.v(9, 1);
    }

    public void J3(i1.b0.a aVar, int i2) {
        int i3;
        if (g.e.f2290a == null || !g.e.k()) {
            return;
        }
        Chip chip2 = (Chip) g.e.f2290a;
        String strV = chip2.v();
        if (o1.s0.t(strV)) {
            return;
        }
        if ((SystemProperties.get("sys.fyt.serialdebug", Camera.Parameters.FLASH_MODE_ON).equalsIgnoreCase(Camera.Parameters.FLASH_MODE_ON) || (i3 = o0.e.f16759a) == 2 || i3 == 1) && chip2.w().equals(strV)) {
            o1.k.a().post(new p(strV));
        } else {
            chip2.r(chip2.v(), i2).i(aVar);
        }
    }

    public void K2() {
        g.g gVar = g.e.f2290a;
        if (gVar instanceof Chip) {
            Chip chip2 = (Chip) gVar;
            String strD = m1.c.d(216, o1.s0.o("ro.syu.customized_intent", ProxyProperties.LOCAL_EXCL_LIST));
            if ((chip2 instanceof g.j) && "817".equals(((g.j) chip2).a0())) {
                strD = "Common360_817#19200";
            }
            N2(chip2.y(), strD);
        }
    }

    public void K3() {
        String strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
        if (strO.equals("2") || strO.equals("4") || strO.equals("6") || (strO.equals("7") && Configure.Property.C3031_ECNR_DISABLE.d(0) == 0)) {
            Runnable dVar = strO.equals("2") ? new d() : new e();
            h0.d.f2525c.a(dVar, 0);
            h0.d.f2523a.a(dVar, 0);
            h0.d.f2532j.a(dVar, 1);
        }
    }

    public int[] L2() {
        int[] iArr = {8, 8};
        if (o1.s0.l("ro.syu.sound_field.wholecar", false)) {
            return iArr;
        }
        if (!o1.s0.l("persist.syu_ms.sound_field.driverside", false)) {
            nt ntVar = pt.f9197d;
            return ntVar != null ? ntVar.K2() : iArr;
        }
        int[] iArr2 = {0, 0};
        if (pt.W == 1) {
            // fill-array-data instruction
            iArr2[0] = 16;
            iArr2[1] = 0;
        }
        return iArr2;
    }

    public void L3() {
    }

    @Override // y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public void M2() throws Throwable {
        Log.e("Qin", " ------->> bootReady");
        o1.u.J0("com.youzi.customer.service");
        o1.u.O0();
        o1.u.K0();
        y0.j jVarA3 = y0.j.a3();
        jVarA3.l3("com.android.bluetooth");
        BusKtv.X().Y(App.c());
        if (o1.u.k0(App.c(), "com.ankai.cardvr")) {
            jVarA3.l3("com.ankai.cardvr");
        }
        jVarA3.l3("com.williexing.android.apps.xcdvr1");
        jVarA3.l3("com.maitianiot.rl.carsetapp");
        jVarA3.l3("com.maitianiot.rl.carservice");
        jVarA3.l3("/system/bin/CarplayService");
        jVarA3.l3("com.syu.carlink");
        o1.l.a().postDelayed(new x(), 500L);
        o1.u.m("com.example.clxycontrolservice.check", "com.example.clxycontrolservice");
        d3(this.f16407i);
        w3(this.f16406h);
        o1.u.N0();
        h1.a.d().n(Configure.Property.MD_SHARE_VOICE_KEY.b(true));
        h1.a.d().o(Configure.Property.MD_SHARE_VOICE_ACTION_KEY.b(true));
    }

    public void M3(int i2, int i3) {
        int[] iArr = this.f16408j;
        if (iArr[0] == i2 && iArr[1] == i3) {
            return;
        }
        iArr[0] = i2;
        iArr[1] = i3;
        u0.d.I3(145, i2, i3);
        E3(1015, this.f16408j);
        this.f16403e.e(1015);
    }

    public boolean N2(String str, String str2) {
        int i2;
        g.g gVar = g.e.f2290a;
        boolean z2 = false;
        if (!(gVar instanceof Chip)) {
            return false;
        }
        Log.e("Device", "commonBoardSerialCustomDev path: " + str + " DataDvd.sModuleId : " + o0.e.f16759a);
        boolean z3 = ((Chip) gVar).w().equals(str) && (SystemProperties.get("sys.fyt.serialdebug", "off").equalsIgnoreCase(Camera.Parameters.FLASH_MODE_ON) || (i2 = o0.e.f16759a) == 2 || i2 == 1);
        if (o1.s0.t(str2)) {
            str2 = o1.s0.o("ro.syu.customized_intent", str2);
        }
        Log.e("Device", "commonBoardSerialCustomDev tpye: " + str2);
        if (WifiEnterpriseConfig.EMPTY_VALUE.equals(str2) || "BBApannel#38400".equals(str2)) {
            u0.i.l3().s4(str2);
            return false;
        }
        if (!str2.isEmpty()) {
            if (z3) {
                o1.k.a().post(new j(str));
                return false;
            }
            String[] strArrSplit = str2.split("#");
            String str3 = strArrSplit[0];
            try {
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                ((Chip) g.e.f2290a).r(str, iIntValue).j(str3, iIntValue);
                z2 = true;
            } catch (Exception unused) {
            }
            if (z2) {
                u0.i.l3().s4(str2);
            }
        }
        return z2;
    }

    public void N3(int i2) {
        if (i2 < 0 || i2 > 100 || this.f16412n == i2) {
            return;
        }
        T3(i2);
        ((Chip) g.e.f2290a).o(i2);
    }

    public void O2() throws Throwable {
        W2();
        g.g gVar = g.e.f2290a;
        if (gVar instanceof Chip) {
            ((Chip) gVar).S(false);
        }
    }

    public void O3(int[] iArr, int[] iArr2) {
        if (o1.s0.h(iArr, 2) && o1.s0.h(iArr, 2)) {
            int[] iArrE = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfDay", ProxyProperties.LOCAL_EXCL_LIST));
            int[] iArrE2 = o1.s0.E(o1.s0.o("ro.syu.brightLevelOfNight", ProxyProperties.LOCAL_EXCL_LIST));
            if (o1.s0.h(iArrE, 2)) {
                iArr = iArrE;
            }
            u0.b.Y2 = iArr;
            if (o1.s0.h(iArrE, 2)) {
                iArr2 = iArrE2;
            }
            u0.b.Z2 = iArr2;
            u0.b.b3 = new m();
        }
    }

    @Override // y.c
    public void P0(y.b bVar, int i2) {
    }

    public void P2() {
    }

    public void P3() throws Throwable {
        HashMap<String, String> map;
        Configure configure = new Configure();
        configure.b(f16396x);
        u0.b.S2 = 0;
        u0.b.U2 = 0;
        u0.b.y3 = ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT;
        if (!f16398z || (map = A) == null) {
            s3(configure.a(Configure.Key.DVD_MODULE.f302a, ProxyProperties.LOCAL_EXCL_LIST).trim());
            o3(configure.a(Configure.Key.AUDIO_MODULE.f302a, ProxyProperties.LOCAL_EXCL_LIST).trim());
            if (!f1.o.g().m()) {
                u3(((Chip) g.e.f2290a).D());
            }
            p3(configure.a(Configure.Key.BLUETOOTH_MODULE.f302a, ProxyProperties.LOCAL_EXCL_LIST).trim());
            f0.c.X2().Z2();
        } else {
            s3(map.get("dvd"));
            o3(A.get("audio_ic"));
            if (!f1.o.g().m()) {
                u3(A.get("image_ic"));
            }
            p3(A.get("bluetooth_type"));
        }
        String strA = configure.a(Configure.Key.KEEP_SERVICES.f302a, ProxyProperties.LOCAL_EXCL_LIST);
        this.f16406h = strA;
        if (strA.endsWith(".json")) {
            File file = new File(this.f16406h);
            if (file.exists() && file.isFile()) {
                this.f16406h = q1.a.d(file.getPath(), ProxyProperties.LOCAL_EXCL_LIST);
            }
        }
        this.f16407i = configure.a(Configure.Key.DISABLE_PACKAGES.f302a, ProxyProperties.LOCAL_EXCL_LIST);
        h0.e.D();
    }

    public void Q2() {
        if (o1.u.k0(App.c(), "com.syu.panoramic") || g.f.h()) {
            c.f.e().k(559, new l());
        }
    }

    public void Q3(String str) {
        if (o1.s0.t(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.has("pkg") ? jSONObject.getString("pkg") : null;
                String string2 = jSONObject.has(Camera.Parameters.SCENE_MODE_ACTION) ? jSONObject.getString(Camera.Parameters.SCENE_MODE_ACTION) : null;
                String string3 = jSONObject.has("class") ? jSONObject.getString("class") : null;
                boolean z2 = !jSONObject.has("keep_alive") || jSONObject.getBoolean("keep_alive");
                long j2 = jSONObject.has("startup") ? jSONObject.getLong("startup") : 0L;
                if (string != null && (string2 != null || string3 != null)) {
                    b.d.i(string, string3, string2, z2, j2);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void R2() throws Throwable {
        W2();
    }

    public boolean R3() {
        return u0.b.f17315f == 1 && y0.f.C0 > 30;
    }

    public void S2() throws Throwable {
        if (g.e.p() == 42 || g.e.p() == 47 || g.e.p() == 48) {
            g.g gVar = g.e.f2290a;
            if (gVar instanceof g.j) {
                ((g.j) gVar).b0(1);
            }
        }
        g.g gVar2 = g.e.f2290a;
        if (gVar2 instanceof Chip) {
            ((Chip) gVar2).S(!g.e.j(63));
        }
        o0.e.f16780k0 = SystemProperties.getInt("sys.syu.dvd_external", 0) == 1 ? 0 : 1;
        u0.b.Z3 = true;
        u0.b.g4 = SystemProperties.getBoolean("sys.syu.no_audio_mute", false);
        CmdBtSG9832.f13566v = -1;
        CmdBtSG9832.f13565u = false;
        P3();
        e1.c cVarN = e1.c.n();
        if (cVarN instanceof e1.e) {
            ((e1.e) cVarN).Q(true);
        }
        int iE = g.e.e();
        if (w0.d.f17784a == 1 && (g.e.p() == 48 || iE == 44 || iE == 60 || iE == 46 || iE == 47)) {
            v3("AUTO");
        }
        K2();
    }

    public boolean S3(String str) {
        boolean z2 = (!m3() || "NOR".equals(k4.f16509c) || "BUG".equals(k4.f16509c) || str.contains(k4.f16509c)) ? false : true;
        if (!z2) {
            z.k.s(1, 0, 52);
        }
        return z2;
    }

    public void T2() {
        z.k.g("/dev/ttyS2");
    }

    public void T3(int i2) {
        if (i2 < 0 || i2 > 100 || this.f16412n == i2) {
            return;
        }
        this.f16412n = i2;
        u0.d.I3(209, i2);
        this.f16403e.q(1017, this.f16412n);
        this.f16403e.e(1017);
    }

    public void U2() throws Throwable {
        C32107.z1 -= 2;
        C32107.A1 -= 2;
        X2();
    }

    public void V2() throws Throwable {
        u0.b.W2 = 60;
        u0.b.X2 = 50;
        U2();
    }

    public void W2() throws Throwable {
        U2();
    }

    public void X2() throws Throwable {
        u0.c.f17378j.a(new c(), 1);
        K3();
        o0.e.f16780k0 = SystemProperties.getInt("sys.syu.dvd_external", 0) == 1 ? 0 : 1;
        u0.b.Z3 = true;
        u0.b.g4 = SystemProperties.getBoolean("sys.syu.no_audio_mute", false);
        CmdBtSG9832.f13566v = -1;
        CmdBtSG9832.f13565u = false;
        P3();
        if (w0.d.f17784a == 1) {
            v3("AUTO");
        }
        K2();
        r0.a.X2();
    }

    @Override // y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    public void Y2() throws Throwable {
        U2();
        g.g gVar = g.e.f2290a;
        if (gVar instanceof Chip) {
            ((Chip) gVar).S((g.e.j(66) || g.e.j(71)) ? false : true);
        }
    }

    @Override // y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        AudioDevice audioDeviceW;
        int i3;
        if (i2 == 1000 && (audioDeviceW = AudioDevice.W()) != null) {
            int length = audioDeviceW.X(1).length;
            if (iArr == null || iArr.length < (i3 = length + 1) || iArr[0] <= 8) {
                return;
            }
            int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, 1, i3);
            audioDeviceW.Z0(iArr[0], iArrCopyOfRange);
            E3(iArr[0] + 1000, iArrCopyOfRange);
        }
    }

    public void Z2() {
        g.f.j();
    }

    public void a3() throws Throwable {
        K3();
        o0.e.f16780k0 = SystemProperties.getInt("sys.syu.dvd_external", 0) == 1 ? 0 : 1;
        u0.b.Z3 = true;
        u0.b.g4 = SystemProperties.getBoolean("sys.syu.no_audio_mute", false);
        CmdBtSG9832.f13566v = -1;
        CmdBtSG9832.f13565u = false;
        P3();
        if (w0.d.f17784a == 1) {
            v3("AUTO");
        }
        K2();
    }

    public void b3() {
        g.f.l();
    }

    public void d3(String str) {
        if (o1.s0.t(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String string = jSONArray.getString(i2);
                if (o1.u.k0(App.c(), string)) {
                    u0.d.m0(string, false);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void e3(boolean z2) {
        if (this.f16409k != z2) {
            this.f16409k = z2;
            u0.d.I3(144, z2 ? 1 : 0);
            this.f16403e.q(1014, this.f16409k ? 1 : 0);
            this.f16403e.e(1014);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void f3(boolean z2) {
        if (g.e.f2290a instanceof Chip) {
            if (this.f16410l != z2) {
                Log.e("AA", "===========>>>  isAutoFanCtrl : " + this.f16409k + " last isFanEnable : " + this.f16410l + " TO " + z2);
                this.f16410l = z2;
                u0.d.p0(z2 ? 1 : 0);
                this.f16403e.q(Process.VPN_UID, this.f16410l ? 1 : 0);
                this.f16403e.e(Process.VPN_UID);
            }
            ((Chip) g.e.f2290a).p(z2);
            if (!this.f16410l) {
                N3(0);
                return;
            }
            int i2 = this.f16413o;
            int[] iArr = this.f16408j;
            int i3 = i2 >= iArr[0] ? 1 : 0;
            if (i3 == 1) {
                i3 += (int) (((i2 - iArr[0]) / (120 - iArr[0])) * 9.0f);
            }
            N3(i3 * 10);
        }
    }

    public void g3(boolean z2) {
        if (this.f16402d != z2) {
            this.f16402d = z2;
            String name = AudioManager.class.getName();
            Class cls = Boolean.TYPE;
            if (o1.d0.c(name, "setAudioSwitch2iis", cls) != null) {
                o1.d0.e(AudioManager.class.getName(), a.f.f(), "setAudioSwitch2iis", new Class[]{cls}, Boolean.valueOf(!z2));
            } else {
                String name2 = AudioManager.class.getName();
                AudioManager audioManagerF = a.f.f();
                Class cls2 = Integer.TYPE;
                o1.d0.e(name2, audioManagerF, "setWiredDeviceConnectionState", new Class[]{cls2, cls2, String.class, String.class}, 8, Integer.valueOf(z2 ? 1 : 0), ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
            }
            y0.h.M();
        }
    }

    public int h3() {
        int i2 = this.f16404f;
        if (i2 == 7) {
            return 2;
        }
        return (i2 == 9 || i2 == 13 || i2 == 10 || i2 == 5) ? 12 : -1;
    }

    public int[] i3(int i2, int[] iArr) {
        int[] iArrI = this.f16403e.i(i2);
        return (iArrI != null || iArr == null) ? iArrI : iArr;
    }

    public void j3() {
        L3();
        qt.f9700a.a(this, 1);
        u0.c.f17381m.a(this.f16419u, 1);
        u0.c.f17371c.a(this.f16416r, 0);
        u0.c.f17376h.a(this.f16416r, 1);
        o1.y yVar = u0.c.f17394z;
        yVar.a(this.f16420v, 1);
        yVar.a(this.f16418t, 1);
    }

    public boolean k3(int[] iArr, int i2) {
        return iArr != null && iArr.length >= i2;
    }

    public boolean l3() {
        return this.f16402d;
    }

    public boolean m3() {
        return !g.e.i(g.e.p());
    }

    public boolean n3() {
        return Configure.Property.CLEANUP_WHEN_SLEEP.b(true);
    }

    public void o3(String str) {
        Log.e("module", "===================loadAudio type :  " + str);
        String str2 = LinkCapabilities.Role.DEFAULT;
        if (str == null || str.isEmpty() || "AUTO".equalsIgnoreCase(str)) {
            String str3 = SystemProperties.get("ro.sys.audio_ic", ProxyProperties.LOCAL_EXCL_LIST);
            Log.e("module", "===================loadAudio force set type :  " + str);
            if (str3.isEmpty()) {
                str3 = SystemProperties.get("persist.sys.syu.audio", LinkCapabilities.Role.DEFAULT);
                if ("NONE".equals(str3)) {
                    str3 = LinkCapabilities.Role.DEFAULT;
                }
            }
            if (b.b.f().c(str3)) {
                str2 = str3;
            }
            o3(str2);
            return;
        }
        if (!LinkCapabilities.Role.DEFAULT.equalsIgnoreCase(str)) {
            z.a.f18167v.f(((Chip) g.e.f2290a).u(str));
        }
        if ("32107".equalsIgnoreCase(str)) {
            y0.h.V(6);
        } else if ("7602".equalsIgnoreCase(str)) {
            y0.h.V(7);
        } else {
            if ("3702".equalsIgnoreCase(str)) {
                y0.h.V(1);
            } else if ("2313".equalsIgnoreCase(str)) {
                y0.h.V(8);
            } else if ("8288".equalsIgnoreCase(str)) {
                y0.h.V(2);
            } else if ("7729".equalsIgnoreCase(str)) {
                y0.h.V(9);
            } else if ("32107S".equalsIgnoreCase(str)) {
                y0.h.V(10);
            } else if ("7604".equalsIgnoreCase(str)) {
                y0.h.V(11);
            } else if ("du561".equalsIgnoreCase(str)) {
                y0.h.V(12);
            } else if ("du561n".equalsIgnoreCase(str)) {
                if (g.f.n(8)) {
                    y0.h.V(18);
                } else {
                    y0.h.V(17);
                }
            } else if ("7738".equalsIgnoreCase(str)) {
                if (g.f.n(14)) {
                    y0.h.V(20);
                } else if (g.f.f(11)) {
                    y0.h.V(15);
                } else {
                    y0.h.V(13);
                }
            } else if ("7738FC".equalsIgnoreCase(str)) {
                y0.h.V(14);
            } else if ("7739".equalsIgnoreCase(str)) {
                if (o1.s0.m("sys.lsec.ext_dsp", 0) == 2) {
                    y0.h.V(21);
                } else {
                    y0.h.V(16);
                }
            } else if (LinkCapabilities.Role.DEFAULT.equalsIgnoreCase(str)) {
                y0.h.V(4);
                if (!g.f.n(14)) {
                    g3((g.f.r() || g.f.q()) ? false : true);
                }
            }
        }
        AudioDevice audioDeviceW = AudioDevice.W();
        if (audioDeviceW != null) {
            H3(audioDeviceW);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013 A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:3:0x0002, B:5:0x0008, B:10:0x001b, B:12:0x003b, B:15:0x005c, B:17:0x0064, B:20:0x006d, B:48:0x00c1, B:50:0x00cf, B:49:0x00c9, B:23:0x0078, B:26:0x0086, B:28:0x008c, B:30:0x0094, B:32:0x009a, B:34:0x00a0, B:36:0x00a6, B:38:0x00ac, B:42:0x00b5, B:44:0x00b9, B:9:0x0013), top: B:56:0x0002 }] */
    public void p3(String str) {
        String strO;
        if (str != null) {
            try {
                if (str.isEmpty() || "AUTO".equalsIgnoreCase(str)) {
                    strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
                } else {
                    strO = str;
                }
            } catch (Exception unused) {
                if (o1.s0.t(str)) {
                    return;
                }
                q3(str);
                return;
            }
        } else {
            strO = o1.s0.o("sys.fyt.bluetooth_type", "0");
        }
        int iIntValue = Integer.valueOf(strO).intValue();
        Log.e("module", "===================loadBluetooth type :  " + iIntValue);
        if (iIntValue >= 0) {
            String str2 = ProxyProperties.LOCAL_EXCL_LIST + iIntValue;
            String str3 = "INNER";
            boolean z2 = false;
            if (b.b.f().d(str2)) {
                if ("1".equalsIgnoreCase(str2) || "8".equalsIgnoreCase(str2)) {
                    h0.c.f2496g = true;
                    str3 = "RDA";
                } else if ("2".equalsIgnoreCase(str2)) {
                    str3 = "IVT";
                } else if ("3".equalsIgnoreCase(str2) || "4".equalsIgnoreCase(str2) || "5".equalsIgnoreCase(str2) || "7".equalsIgnoreCase(str2) || "6".equalsIgnoreCase(str2)) {
                    if ("4".equalsIgnoreCase(str2) || "6".equalsIgnoreCase(str2) || "7".equalsIgnoreCase(str2)) {
                        h0.c.f2496g = true;
                    } else {
                        z2 = true;
                    }
                    str3 = "RDA";
                }
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                int[] iArr = y0.f.f18085z0;
                iArr[2] = 6;
                iArr[3] = 6;
            } else {
                int[] iArr2 = y0.f.f18085z0;
                iArr2[2] = 2;
                iArr2[3] = 3;
            }
            q3(str3);
        }
    }

    public void q3(String str) {
        if ("INNER".equalsIgnoreCase(str)) {
            h0.e.H(4);
            y0.e eVar = y0.f.f18029b;
            if (eVar instanceof AudioDevice) {
                ((AudioDevice) eVar).O0(true);
                return;
            }
            return;
        }
        if ("RDA".equalsIgnoreCase(str)) {
            o1.k.a().postDelayed(new f(), 3000L);
        } else if ("IVT".equalsIgnoreCase(str)) {
            o1.k.a().postDelayed(new g(), 3000L);
        } else if ("WQBT".equalsIgnoreCase(str)) {
            F3("/dev/ttyS0", 115200);
        }
    }

    public void r3(int i2) {
        if (z3(i2)) {
        }
        switch (i2) {
            case 24:
            case 67:
            case 76:
                l4.k();
                break;
            case 47:
                l4.k();
                u0.a.f17288h[13] = 24;
                int i3 = y0.f.f18026a;
                if (i3 == 1) {
                    int[] iArr = y0.b.f17947b;
                    iArr[13] = iArr[7];
                    break;
                } else if (i3 == 2) {
                    y0.d.f18010a[13] = 1;
                    y0.d.f18012c[13] = 0;
                    y0.d.f18011b[13] = 3;
                    break;
                }
                break;
            case 101:
            case 139:
            case 131173:
            case 131316:
            case 131372:
            case 196659:
            case 196852:
            case 196908:
            case 262195:
            case 262276:
            case 327924:
            case 458803:
            case 458912:
            case 458996:
            case 459164:
            case 524448:
            case 655734:
            case 786845:
            case 917748:
            case 2228678:
            case 2294214:
            case 2359750:
            case 2425187:
            case 2425286:
            case 2490723:
            case 2556259:
            case 2621795:
            case 2687331:
            case 2752867:
            case 2884030:
            case 2949566:
            case 3015102:
            case 3211365:
            case 3276901:
            case 3670067:
            case 3735603:
            case 3801139:
            case 3866675:
            case 3932614:
            case 3998150:
            case 4063606:
            case 4063687:
            case 4128819:
            case 4129142:
            case 4129223:
            case 4194756:
            case 4260292:
            case 4325828:
            case 4390963:
            case 4391364:
            case 4456900:
            case 4522436:
            case 4587972:
            case 4653508:
            case 4719047:
            case 5374407:
            case 6095245:
            case 6160781:
            case 6226317:
            case 6291853:
            case 6357389:
            case 6422925:
            case 6488438:
            case 6488461:
            case 6553974:
            case 6553997:
            case 6619533:
            case 6619589:
            case 6619590:
            case 6685046:
            case 6685069:
            case 6685125:
            case 6750582:
            case 6750605:
            case 6750661:
            case 6816141:
            case 6816197:
            case 6881654:
            case 6881732:
            case 6947190:
            case 7143758:
            case 7799236:
            case 7930308:
            case 8323366:
            case 8454438:
            case 8781936:
            case 8847654:
            case 9306564:
            case 9372100:
            case 9437636:
            case 9634248:
            case 9699784:
            case 10027069:
            case 10682823:
            case 10748359:
            case 11076036:
            case 11076038:
            case 11141572:
            case 11141574:
            case 11207108:
            case 11207110:
            case 11272646:
            case 11403716:
            case 12124614:
            case 12190150:
            case 12255686:
            case 12321222:
            case 12386758:
            case 12452294:
            case 12517830:
            case 12583366:
            case 12648902:
            case 12714438:
            case 12779974:
            case 12845510:
            case 12911046:
            case 12976582:
            case 14090692:
            case 14811588:
            case 14877124:
            case 14942660:
            case 15008196:
            case 15073732:
            case 15139268:
            case 15204804:
            case 15270340:
            case 16122311:
            case 16187847:
            case 16449989:
            case 16515525:
            case 16581061:
            case 16646583:
            case 16646597:
                if ((pt.f9197d instanceof o1.q) && !st.u()) {
                    String strD = l4.d();
                    if (!TextUtils.isEmpty(strD)) {
                        this.f16400b = z.d.a(strD);
                        z.k.e(strD, 38400, (o1.q) pt.f9197d);
                        this.f16401c = new z.b(z.a.f18162q, z.a.f18154i, (o1.q) pt.f9197d, 38400);
                        break;
                    }
                }
                break;
            case 175:
            case 65858:
            case 65860:
            case 131394:
            case 131396:
            case 131403:
            case 131405:
                int i4 = y0.f.f18026a;
                if (i4 == 1) {
                    int[] iArr2 = y0.b.f17949d;
                    System.arraycopy(iArr2, 1, this.f16399a, 0, 36);
                    System.arraycopy(new int[]{194, 191, 188, 185, 182, 179, 176, 173, 170, 167, 166, 165, 164, 163, 162, 161, 160, 159, 158, 157, 156, 155, 154, 153, 152, 151, 150, 149, 148, 147, 146, 145, 144, 143, 142, 141}, 0, iArr2, 1, 36);
                } else if (i4 == 2) {
                    int[] iArr3 = y0.d.f18021l;
                    System.arraycopy(iArr3, 1, this.f16399a, 0, 36);
                    System.arraycopy(new int[]{13, 22, 48, 60, 68, 73, 78, 83, 88, 93, 98, 103, 108, 114, 119, 124, 129, 134, 139, 143, 148, 152, 156, 160, 164, 170, 174, 178, 182, 185, 188, 191, 193, 195, 197, 198}, 0, iArr3, 1, 36);
                    y0.d.q();
                }
                y0.h.M();
                break;
            case 317:
            case 348:
            case 442:
            case 65884:
            case 196925:
            case 262461:
                int i5 = e1.a.f1692a;
                if (i5 == 2) {
                    u0.b.w4[8] = 23;
                } else if (i5 == 5) {
                    u0.b.w4[8] = 2;
                } else if (i5 == 0) {
                    u0.b.w4[8] = 3;
                }
                if (y0.f.f18026a == 1) {
                    y0.h.V(5);
                }
                break;
            case 345:
            case 65826:
            case 65881:
            case 131417:
            case 196729:
            case 196953:
            case 262265:
            case 262465:
            case 262489:
            case 327801:
            case 328025:
            case 393337:
            case 458873:
            case 524409:
            case 524633:
            case 589945:
            case 655481:
                if ((pt.f9197d instanceof o1.q) && !st.u()) {
                    String strD2 = l4.d();
                    if (!TextUtils.isEmpty(strD2)) {
                        this.f16400b = z.d.a(strD2);
                        z.k.e(strD2, 38400, (o1.q) pt.f9197d);
                        this.f16401c = new z.b(z.a.f18162q, z.a.f18154i, (o1.q) pt.f9197d, 38400);
                        break;
                    }
                }
                break;
            case 418:
                AudioDevice audioDeviceW = AudioDevice.W();
                if (audioDeviceW != null && (audioDeviceW instanceof C32107)) {
                    C32107.z1 = 13;
                    C32107.A1 = 1;
                    audioDeviceW.l(y0.f.E);
                    break;
                }
                break;
            case 65853:
            case 131389:
            case 131420:
            case 131497:
            case 196956:
            case 262492:
            case 328028:
            case 393533:
            case 459069:
            case 459100:
            case 524605:
            case 524636:
            case 590172:
            case 655708:
            case 721244:
            case 786780:
                u0.b.j4 = 0;
                int i6 = e1.a.f1692a;
                if (i6 == 2) {
                    u0.b.w4[8] = 25;
                } else if (i6 == 0) {
                    u0.b.w4[8] = 23;
                } else if (i6 == 5) {
                    u0.b.w4[8] = 2;
                }
                if (y0.f.f18026a == 1) {
                    y0.h.V(5);
                }
                break;
            case 197052:
            case 262588:
            case 393662:
            case 721340:
            case 852412:
            case 917948:
            case 917950:
            case 983484:
            case 1049020:
            case 1114556:
            case 1180092:
            case 1245628:
            case 1311164:
            case 1704382:
            case 1900988:
            case 3080636:
            case 3277244:
            case 3408318:
            case 3473854:
                int[] iArr4 = u0.b.k3;
                iArr4[4] = -1;
                iArr4[5] = -1;
                iArr4[2] = -1;
                c.h hVarG = c.h.g(App.c());
                hVarG.b();
                String str = a.b.f22j;
                boolean zQ = o1.u.Q();
                if (zQ) {
                    hVarG.a(new c.h.b(0, 1, str, a.b.f28p));
                } else {
                    hVarG.a(new c.h.b(0, 1, a.b.f27o, a.b.f28p));
                }
                if (zQ) {
                    hVarG.a(new c.h.b(1, 3, str, "com.syu.btav"));
                    hVarG.a(new c.h.b(2, 8, str, a.b.f38z));
                } else {
                    hVarG.a(new c.h.b(1, 3, a.b.f23k, "com.syu.bt.act.ActBtAvStart", a.b.f24l));
                    hVarG.a(new c.h.b(2, 8, a.b.f37y, a.b.f38z));
                }
                hVarG.a(new c.h.b(3, 9, a.b.A, a.b.B));
                break;
            case 852424:
            case 917960:
            case 1180096:
            case 1245632:
            case 1245639:
            case 1311168:
            case 1311175:
            case 1376704:
            case 1376711:
            case 1442247:
            case 1704384:
            case 1769920:
            case 2359744:
            case 2425280:
            case 2687310:
            case 2752846:
            case 2818382:
            case 2883918:
            case 2949568:
            case 3015104:
            case 3146176:
            case 3211712:
            case 3342784:
            case 3801543:
            case 3867079:
            case 3932615:
            case 3998151:
            case 7209416:
            case 7274952:
            case 7471438:
            case 7536974:
            case 7602510:
            case 7668046:
            case 7864775:
            case 7930311:
            case 7995847:
            case 8061383:
            case 8061384:
            case 8126920:
            case 8192456:
            case 8257992:
            case 9241032:
            case 9306568:
            case 9372104:
            case 9437640:
            case 9568712:
            case 12779975:
            case 12845511:
            case 14352839:
                if ((pt.f9197d instanceof o1.q) && !st.u()) {
                    String strD3 = l4.d();
                    if (!TextUtils.isEmpty(strD3)) {
                        this.f16400b = z.d.a(strD3);
                        z.k.e(strD3, 19200, (o1.q) pt.f9197d);
                        this.f16401c = new z.b(z.a.f18162q, z.a.f18154i, (o1.q) pt.f9197d, 19200);
                        break;
                    }
                }
                break;
            case 1442231:
            case 3801527:
                if (e1.a.f1692a == 2) {
                    u0.b.w4[8] = 2;
                }
                break;
            case 3014954:
            case 3080490:
            case 3932458:
            case 3997994:
            case 4194602:
            case 4784426:
            case 4849962:
            case 5112263:
            case 5177799:
            case 5243335:
            case 5308871:
            case 5505479:
            case 10027306:
            case 10092842:
            case 10158378:
            case 10223914:
                if ((pt.f9197d instanceof o1.q) && !st.u()) {
                    String strD4 = l4.d();
                    if (!TextUtils.isEmpty(strD4)) {
                        this.f16400b = z.d.a(strD4);
                        z.k.e(strD4, 115200, (o1.q) pt.f9197d);
                        this.f16401c = new z.b(z.a.f18162q, z.a.f18154i, (o1.q) pt.f9197d, 115200);
                        break;
                    }
                }
                break;
            case 3146026:
                c.f.e().k(616, new n());
                c.f.e().k(617, new o());
                break;
            case 8847799:
                if (pt.f9197d instanceof o1.q) {
                    String strD5 = l4.d();
                    if (!TextUtils.isEmpty(strD5)) {
                        this.f16400b = z.d.a(strD5);
                        z.k.e(strD5, 19200, (o1.q) pt.f9197d);
                        this.f16401c = new z.b(z.a.f18162q, z.a.f18154i, (o1.q) pt.f9197d, 19200);
                        break;
                    }
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        z.b bVar = this.f16401c;
        if (bVar != null) {
            bVar.a();
            this.f16401c = null;
        }
        z.b bVar2 = this.f16400b;
        if (bVar2 != null) {
            bVar2.b();
            this.f16400b = null;
        }
        G3(pt.f9193b);
        r3(pt.f9191a);
    }

    public void s3(String str) {
        Log.e("module", "===================loadDvd type :  " + str);
        if (str == null || str.isEmpty() || "AUTO".equalsIgnoreCase(str)) {
            s3(SystemProperties.get("sys.syu.dvd_type", WifiEnterpriseConfig.EMPTY_VALUE));
            return;
        }
        boolean z2 = g.f.f(7) && SystemProperties.get("sys.fyt.serialdebug", Camera.Parameters.FLASH_MODE_ON).equalsIgnoreCase(Camera.Parameters.FLASH_MODE_ON);
        if (!str.isEmpty() && !str.equals(WifiEnterpriseConfig.EMPTY_VALUE) && z2) {
            o1.k.a().post(new h());
            return;
        }
        if ("8202".equalsIgnoreCase(str)) {
            z.k.f("/dev/ttyS1");
        } else if ("8288".equalsIgnoreCase(str)) {
            z.k.g("/dev/ttyS1");
        } else {
            o0.g.y(0);
        }
    }

    public void t3() {
        int iH = this.f16403e.h(Process.VPN_UID, this.f16411m[1]);
        this.f16409k = this.f16403e.h(1014, this.f16411m[0]) == 1;
        this.f16408j = i3(1015, this.f16408j);
        Log.e("AA", "===========>>> loadFanController isAutoFanCtrl : " + this.f16409k + " last fanEnable : " + iH);
        f3(iH == 1);
        u0.d.I3(144, this.f16409k ? 1 : 0);
        u0.d.I3(145, this.f16408j);
        l4.a(this.f16421w);
    }

    public void u3(String str) {
        Log.e("module", "===================loadImage type :  " + str);
        if (str == null || str.isEmpty()) {
            e1.b.c(0);
            return;
        }
        if ("2850".equalsIgnoreCase(str)) {
            e1.b.c(8);
        } else if ("6911".equalsIgnoreCase(str)) {
            e1.b.c(9);
        } else if ("V2854".equalsIgnoreCase(str)) {
            e1.b.c(10);
        } else if ("2815".equalsIgnoreCase(str)) {
            e1.b.c(12);
        } else if ("PR2100".equalsIgnoreCase(str)) {
            e1.b.c(11);
        } else if ("2860".equalsIgnoreCase(str)) {
            e1.b.c(13);
        }
        e1.c cVarN = e1.c.n();
        if (cVarN != null) {
            I3(cVarN);
        }
    }

    public void v3(String str) {
        Log.e("module", "===================loadRadio type :  " + str + " externalfm: " + SystemProperties.getInt("persist.fyt.externalfm", 0));
        if (str == null || str.isEmpty() || "AUTO".equalsIgnoreCase(str)) {
            if (SystemProperties.getInt("persist.fyt.externalfm", 0) == 1) {
                w0.f.l(4);
                return;
            } else {
                w0.f.l(3);
                return;
            }
        }
        if ("INNER".equalsIgnoreCase(str)) {
            w0.f.l(3);
        } else if ("OUTER".equalsIgnoreCase(str)) {
            w0.f.l(4);
        }
    }

    public void w3(String str) throws Throwable {
        String strE = q1.a.e(App.c().getResources().openRawResource(R.raw.services), ProxyProperties.LOCAL_EXCL_LIST);
        if (!o1.s0.t(strE)) {
            Q3(strE);
        }
        if (o1.s0.t(str)) {
            return;
        }
        Q3(str);
    }

    @Override // f1.o.c
    public void x0(f1.q qVar) {
        if (qVar != null && qVar.G == 8) {
            if (g.e.j(70)) {
                qVar.G(5, 3);
                if (Configure.Property.S869_AUX_IN_BACK.b(false)) {
                    qVar.G(2, 1);
                }
            }
            int i2 = qVar.f2180h;
            if (i2 == 2) {
                qVar.G(16, 3);
            } else if (i2 == 1) {
                qVar.G(15, 1);
            }
        }
    }

    public void x3() throws Throwable {
        g.g gVar = g.e.f2290a;
        if (gVar instanceof Chip) {
            ((Chip) gVar).k(this);
        }
        Q2();
        this.f16404f = g.e.a();
        Log.e("module", "================>>> " + this + " chip : " + this.f16404f);
        int i2 = this.f16404f;
        if (i2 != 7) {
            if (i2 == 5) {
                p3(ProxyProperties.LOCAL_EXCL_LIST);
            } else {
                z.k.d();
            }
        }
        switch (this.f16404f) {
            case 1:
                T2();
                break;
            case 3:
                P2();
                break;
            case 4:
                b3();
                break;
            case 5:
                a3();
                break;
            case 6:
                Z2();
                break;
            case 7:
                X2();
                break;
            case 8:
                S2();
                break;
            case 9:
                U2();
                break;
            case 10:
                Y2();
                break;
            case 11:
                W2();
                break;
            case 12:
                O2();
                break;
            case 13:
                V2();
                break;
            case 14:
                R2();
                break;
        }
        if ((g.e.f2290a instanceof Chip) && (y0.f.f18029b instanceof AudioDevice)) {
            ((Chip) g.e.f2290a).j((AudioDevice) y0.f.f18029b);
        }
        if (SystemProperties.getBoolean("sys.syu.modle_ui_handle", false)) {
            c.g.b().h(9, new b());
        }
        if (o1.u.k0(App.c(), "com.tencent.wecarspeech")) {
            e.f.l();
        }
    }

    public boolean y3(int i2, int i3) {
        return false;
    }

    public boolean z3(int i2) {
        return false;
    }
}
