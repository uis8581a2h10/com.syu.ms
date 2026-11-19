package module.canbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.videoeditor.MediaProperties;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.net.wifi.BatchedScanSettings;
import android.net.wifi.WifiStateMachine;
import android.opengl.GLES10;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;
import o1.s0;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class f extends nt implements o1.q {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static int f14039n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static int f14040o0 = 3;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static int f14041p0 = 3;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static int f14042q0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static int f14044s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static int f14045t0;
    public p A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14049b;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static int[] f14043r0 = {1, 1, 2, 3, 4, 5, 8, 9, 6, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7, 1};

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int[] f14046u0 = {0, 2, 3, 5, 6, 8, 9, 10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40};

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final o1.f<o> f14047v0 = new o1.f<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14051c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14053d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14055e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f14057f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{135, 25}, new int[]{32, 56}, new int[]{33, 56}, new int[]{34, -1}, new int[]{35, -1}, new int[]{36, 74}, new int[]{37, -1}, new int[]{38, 75}, new int[]{39, 40}, new int[]{40, 41}, new int[]{41, 42}, new int[]{42, 43}, new int[]{43, 44}, new int[]{44, 45}, new int[]{45, 8}, new int[]{46, 7}, new int[]{47, 30}, new int[]{48, 31}, new int[]{49, 3}, new int[]{50, 4}, new int[]{51, 12}, new int[]{64, 53}, new int[]{65, 66}, new int[]{66, 64}, new int[]{67, 1}, new int[]{68, 25}, new int[]{69, 9}, new int[]{70, 81}, new int[]{71, 1}, new int[]{72, 80}, new int[]{73, 12}, new int[]{74, 72}, new int[]{75, 58}, new int[]{76, 14}, new int[]{77, 55}, new int[]{78, 71}, new int[]{79, 12}, new int[]{80, 38}, new int[]{81, 11}, new int[]{82, 1}, new int[]{96, 34}, new int[]{97, -1}, new int[]{98, 33}, new int[]{99, -1}, new int[]{100, 35}, new int[]{101, -1}, new int[]{102, 32}, new int[]{103, -1}, new int[]{112, 29}, new int[]{113, 6}, new int[]{114, 1}, new int[]{115, 9}, new int[]{116, 30}, new int[]{117, 31}, new int[]{145, 16}, new int[]{146, 4}, new int[]{147, 3}, new int[]{148, 37}, new int[]{149, 28}, new int[]{150, 27}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14059g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14061h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14063i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14065j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f14067k = new RunnableC0076f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14069l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f14071m = new g();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f14073n = new h();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o1.g0 f14074o = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f14075p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f14076q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f14077r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f14078s = 4;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14079t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f14080u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14081v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f14082w = new i();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f14083x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f14084y = new j();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f14085z = new k();
    public String B = ProxyProperties.LOCAL_EXCL_LIST;
    public String C = ProxyProperties.LOCAL_EXCL_LIST;
    public int D = 0;
    public int E = 0;
    public int F = 0;
    public int G = 0;
    public int H = 0;
    public int I = 0;
    public int J = 0;
    public int K = 0;
    public int L = 255;
    public int M = 255;
    public Runnable N = new l();
    public Runnable O = new m();
    public int P = -1;
    public int Q = -1;
    public int R = -1;
    public Runnable S = new n();
    public Runnable T = new a();
    public Runnable U = new b();
    public int V = 0;
    public String W = ProxyProperties.LOCAL_EXCL_LIST;
    public String X = ProxyProperties.LOCAL_EXCL_LIST;
    public Runnable Y = new c();
    public Runnable Z = new d();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f14048a0 = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f14050b0 = -1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f14052c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f14054d0 = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int[] f14056e0 = {34, 204};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f14058f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final byte[] f14060g0 = new byte[1024];

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f14062h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f14064i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f14066j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f14068k0 = 100;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Runnable f14070l0 = new e();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f14072m0 = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.V3((byte) 112, u0.b.l3);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            f fVar = f.this;
            int i3 = fVar.V + 1;
            fVar.V = i3;
            if (i3 % 2 == 1 && ((i2 = u0.b.D) == 9 || i2 == 8 || i2 == 3)) {
                String str = u0.b.l3;
                if (str != null && !fVar.W.equals(str)) {
                    f.this.V3((byte) 112, u0.b.l3);
                    f.this.W = u0.b.l3;
                }
                String str2 = u0.b.m3;
                if (str2 != null && !f.this.X.equals(str2)) {
                    f.this.V3((byte) 113, u0.b.m3);
                    f.this.X = u0.b.m3;
                }
            }
            f fVar2 = f.this;
            if (fVar2.V > 2) {
                fVar2.V = 0;
            }
            int i4 = pt.f9195c;
            if (i4 == 5 || i4 == 6 || i4 == 7) {
                z.k.s(227, -18, 2, 89, 22);
            } else if (i4 == 22 || i4 == 23) {
                z.k.s(227, -18, 2, 89, 17);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i3 == 5 || i3 == 3 || i3 == 4;
            switch (i3) {
                case 0:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    i2 = 2;
                    break;
                case 3:
                case 4:
                case 5:
                    i2 = 1;
                    break;
            }
            if (f.this.f14050b0 != i2) {
                f.this.f14050b0 = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (f.this.f14054d0.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                f.this.f14054d0 = h0.c.f2498h;
                if (f.this.f14054d0 == null) {
                    f.this.f14054d0 = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                f fVar = f.this;
                fVar.e4(fVar.f14050b0, f.this.f14054d0);
                if (f.this.f14052c0 != z4) {
                    f.this.f14052c0 = z4;
                    f.this.f14050b0 = 0;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (f.this.f14068k0 > 100) {
                    f.H3(f.this);
                    if (f.this.f14072m0 == f.this.f14068k0 / 100) {
                        f.this.f14072m0 = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = f.f14045t0 = f.f14046u0[0];
                } else {
                    int unused2 = f.f14045t0 = f.f14046u0[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (f.this.f8513a.f8825b != 1 || f.f14044s0 == f.f14045t0) {
                    return;
                }
                f.this.d4();
            }
        }
    }

    /* JADX INFO: renamed from: module.canbus.f$f, reason: collision with other inner class name */
    public class RunnableC0076f implements Runnable {
        public RunnableC0076f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            int i2 = fVar.f14065j;
            if (i2 > 0) {
                fVar.f14065j = i2 - 1;
            }
            if (fVar.f14065j != 0 || fVar.f14059g) {
                return;
            }
            fVar.f14059g = true;
            z.k.s(227, -57, 1, 1);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.a3();
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.c3();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f14081v) {
                z.k.s(227, -30, 2, 0, f.f14042q0);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(f.this.f14085z);
            f fVar = f.this;
            fVar.f14083x = 5;
            fVar.f14081v = false;
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            int i2 = fVar.f14083x - 1;
            fVar.f14083x = i2;
            if (i2 <= 0) {
                l0.b0.p0(fVar.f14085z);
                f.this.f14083x = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                f fVar2 = f.this;
                fVar2.b4(fVar2.f14074o.b(2, 3));
                f fVar3 = f.this;
                fVar3.c4(fVar3.f14074o.b(3, 3));
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.M = fVar.g3(u0.b.f17354s0);
            if (f.this.M != f.this.L) {
                f fVar2 = f.this;
                int i2 = fVar2.K;
                if (i2 == 0) {
                    z.k.s(227, -55, 5, i2, fVar2.M, 0, 0, 0);
                }
                f fVar3 = f.this;
                fVar3.L = fVar3.M;
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.d4();
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (f.this.P == time.hour && f.this.Q == time.minute && f.this.R == zIs24HourFormat) {
                return;
            }
            z.k.s(227, -56, 4, time.minute, time.hour, zIs24HourFormat ? 1 : 0, 0);
            f.this.P = time.hour;
            f.this.Q = time.minute;
            f.this.R = zIs24HourFormat ? 1 : 0;
        }
    }

    public static class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14102c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14103d;

        public o(int i2, int i3) {
            this.f14100a = i2;
            this.f14103d = i3;
        }

        public synchronized void a(int i2) {
            this.f14101b = i2;
            if (!this.f14102c) {
                this.f14102c = true;
                o1.k.a().postDelayed(this, this.f14103d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 131, 2, this.f14100a, this.f14101b);
            this.f14102c = false;
        }
    }

    public class p extends BroadcastReceiver {
        public p() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:5:0x0022, B:7:0x002c, B:11:0x0039, B:13:0x003d, B:14:0x0044, B:16:0x004b, B:18:0x0053, B:20:0x0061, B:22:0x0067, B:23:0x0076, B:25:0x0080, B:26:0x0088, B:28:0x0092, B:29:0x00af, B:31:0x00b9, B:32:0x00c2, B:34:0x00cc, B:35:0x00d5, B:37:0x00df, B:39:0x00e5, B:41:0x00f0), top: B:46:0x0022 }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"AUTONAVI_STANDARD_BROADCAST_SEND".equals(action) || extras == null) {
                return;
            }
            try {
                boolean z2 = false;
                if (extras.getInt("KEY_TYPE") == 10019) {
                    int i2 = extras.getInt("EXTRA_STATE");
                    if (i2 != 2 && i2 != 39) {
                        switch (i2) {
                            case 8:
                            case 10:
                                f fVar = f.this;
                                fVar.K = 1;
                                fVar.J = 1;
                                z2 = true;
                                break;
                            case 9:
                            case 11:
                            case 12:
                                f fVar2 = f.this;
                                fVar2.K = 0;
                                fVar2.J = 0;
                                z2 = true;
                                break;
                        }
                    } else {
                        f fVar3 = f.this;
                        fVar3.K = 0;
                        fVar3.J = 0;
                        z2 = true;
                    }
                }
                if (extras.getInt("KEY_TYPE") == 10001) {
                    if (!f.this.B.equals(extras.getString("CUR_ROAD_NAME")) && extras.getString("CUR_ROAD_NAME") != null) {
                        f.this.B = extras.getString("CUR_ROAD_NAME");
                        f fVar4 = f.this;
                        fVar4.i3(fVar4.B);
                    }
                    if (f.this.E != extras.getInt("SEG_REMAIN_DIS")) {
                        f.this.E = extras.getInt("SEG_REMAIN_DIS");
                    }
                    if (f.this.D != extras.getInt("ROUTE_REMAIN_DIS")) {
                        f.this.D = extras.getInt("ROUTE_REMAIN_DIS");
                        f.this.H = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                        z2 = true;
                    }
                    if (f.this.F != extras.getInt("CAR_DIRECTION")) {
                        f.this.F = extras.getInt("CAR_DIRECTION");
                        z2 = true;
                    }
                    if (f.this.G != extras.getInt("ROUTE_ALL_TIME")) {
                        f.this.G = extras.getInt("ROUTE_ALL_TIME");
                        z2 = true;
                    }
                    if (f.this.I != extras.getInt("ICON") && extras.getInt("KEY_TYPE") == 10001) {
                        f.this.I = extras.getInt("ICON");
                        z2 = true;
                    }
                }
                if (z2) {
                    f.this.j3();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ p(f fVar, RunnableC0076f runnableC0076f) {
            this();
        }
    }

    public static /* synthetic */ int H3(f fVar) {
        int i2 = fVar.f14072m0;
        fVar.f14072m0 = i2 + 1;
        return i2;
    }

    public static void U3(int i2, int i3) {
        o oVarC = f14047v0.c(i2);
        if (oVarC != null) {
            oVarC.a(i3);
        }
    }

    public static void f4(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (((byte) (b2 & 255)) ^ 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (pt.f9195c != 4) {
            y0.f.C0 = 18;
        } else {
            y0.f.C0 = 30;
        }
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        if (i2 == 41) {
            if (iArr[1] != 0) {
                if (h3()) {
                    f3(161, 1);
                    return;
                } else {
                    e3(9);
                    return;
                }
            }
            if (h3()) {
                f3(161, 0);
                return;
            }
            e3(10);
        }
        if (i2 == 42) {
            if (iArr[1] != 0) {
                if (h3()) {
                    f3(162, 1);
                    return;
                } else {
                    e3(11);
                    return;
                }
            }
            if (h3()) {
                f3(162, 0);
                return;
            } else {
                e3(12);
                return;
            }
        }
        if (i2 == 64) {
            int i3 = iArr[1];
            if (i3 == 0) {
                if (pt.f9203g[5] == 1) {
                    z.k.s(227, -57, 1, 1);
                    return;
                }
                return;
            } else {
                if (i3 == 1 && pt.f9203g[5] == 0) {
                    z.k.s(227, -57, 1, 1);
                    return;
                }
                return;
            }
        }
        if (i2 == 68) {
            if (h3()) {
                if (iArr[1] == 1) {
                    z.k.s(227, -29, 1, 4);
                    return;
                }
                if (iArr[1] == 2) {
                    z.k.s(227, -29, 1, 3);
                    return;
                }
                if (iArr[1] == 3) {
                    z.k.s(227, -29, 1, 6);
                    return;
                }
                if (iArr[1] == 4) {
                    z.k.s(227, -29, 1, 5);
                    return;
                }
                if (iArr[1] == 5) {
                    z.k.s(227, -29, 1, 8);
                    return;
                }
                if (iArr[1] == 6) {
                    z.k.s(227, -29, 1, 7);
                    return;
                }
                if (iArr[1] == 7) {
                    z.k.s(227, -29, 1, 10);
                    return;
                }
                if (iArr[1] == 8) {
                    z.k.s(227, -29, 1, 9);
                    return;
                }
                if (iArr[1] == 9 || iArr[1] == 10) {
                    return;
                }
                if (iArr[1] == 11) {
                    z.k.s(227, -29, 1, 2);
                    return;
                }
                if (iArr[1] == 12) {
                    z.k.s(227, -29, 1, 1);
                    return;
                }
                if (iArr[1] == 15) {
                    if (pt.f9203g[5] == 1) {
                        z.k.s(227, -57, 1, 1);
                        return;
                    }
                    return;
                } else {
                    if (iArr[1] == 16 && pt.f9203g[5] == 0) {
                        z.k.s(227, -57, 1, 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        switch (i2) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1 && h3()) {
                        f3(168, 1);
                        break;
                    }
                } else if (pt.f9203g[10] == 0 && h3()) {
                    f3(169, 1);
                    break;
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        if (!h3()) {
                            e3(16);
                        } else {
                            f3(164, 0);
                        }
                    }
                } else if (pt.f9203g[11] == 0) {
                    if (!h3()) {
                        e3(16);
                    } else {
                        f3(164, 1);
                    }
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        if (!h3()) {
                            e3(2);
                        } else {
                            f3(169, 0);
                        }
                    }
                } else if (pt.f9203g[13] == 0) {
                    if (!h3()) {
                        e3(2);
                    } else {
                        f3(169, 1);
                    }
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (h3()) {
                        int[] iArr2 = pt.f9203g;
                        if (iArr2[65] == 1) {
                            f3(166, 0);
                        } else if (iArr2[15] == 1) {
                            e3(3);
                        }
                    }
                } else if (h3()) {
                    int[] iArr3 = pt.f9203g;
                    if (iArr3[65] == 0) {
                        f3(166, 1);
                    } else if (iArr3[15] == 0) {
                        e3(3);
                    }
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (h3()) {
                        int[] iArr4 = pt.f9203g;
                        if (iArr4[16] == 1) {
                            f3(167, 0);
                        } else if (iArr4[38] == 1) {
                            e3(4);
                        }
                    }
                } else if (h3()) {
                    int[] iArr5 = pt.f9203g;
                    if (iArr5[16] == 0) {
                        f3(167, 1);
                    } else if (iArr5[38] == 0) {
                        e3(4);
                    }
                }
                break;
            case 38:
                if (iArr[1] == 1) {
                    if (pt.f9203g[12] == 0) {
                        if (!h3()) {
                            e3(6);
                        } else {
                            f3(165, 0);
                        }
                    }
                    break;
                } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                    if (!h3()) {
                        e3(5);
                    } else {
                        f3(165, 1);
                    }
                    break;
                }
                break;
            case 39:
                if (iArr[1] != -1) {
                    if (!h3()) {
                        e3(21);
                    } else {
                        f3(160, 0);
                    }
                } else if (!h3()) {
                    e3(20);
                } else {
                    f3(160, 1);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x014a  */
    /* JADX WARN: Code duplicated, block: B:23:0x014d  */
    @Override // k0.nt
    public void S2() {
        this.f14074o.a();
        a4(this.f14074o.b(1, 0));
        u0.c.f17381m.a(this.f14084y, 1);
        st.A(this.f14071m);
        y0.g.f18089d.a(this.f14073n, 1);
        y0.g.f18090e.a(this.f14073n, 1);
        w0.e.f17810a.a(this.f14071m, 1);
        w0.e.f17814e.a(this.f14071m, 1);
        u0.c.f17369a.a(this.f14071m, 1);
        st.A(this.Y);
        st.A(this.f14082w);
        st.A(this.S);
        u0.c.f17383o.a(this.T, 1);
        h0.d.f2525c.a(this.Z, 1);
        h0.d.f2523a.a(this.Z, 1);
        ot otVar = this.f8513a;
        otVar.f8838o = 0;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8832i = 0;
        otVar.f8831h = 0;
        int i2 = pt.f9195c;
        RunnableC0076f runnableC0076f = null;
        if (i2 == 1 || i2 == 2) {
            otVar.f8831h = 1;
        } else if (i2 == 3) {
            otVar.f8832i = 1;
        } else if (i2 == 4) {
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 0;
            otVar.f8825b = 1;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            otVar.f8832i = 0;
            otVar.f8832i = 1;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            if (pt.a()) {
                init();
                l0.b0.a(this.f14070l0);
                W3();
            }
        } else if (i2 != 11 && i2 != 13) {
            switch (i2) {
                case 15:
                    otVar.f8831h = 1;
                    break;
                case 16:
                case 18:
                case 20:
                    otVar.f8829f = 0;
                    otVar.f8830g = 0;
                    otVar.f8831h = 0;
                    otVar.f8824a = new String[]{"com.syu.canbus"};
                    o1.h.f16860a.a(this.N, 1);
                    this.A = new p(this, runnableC0076f);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
                    App.c().registerReceiver(this.A, intentFilter);
                    j3();
                    break;
                case 17:
                case 19:
                case 21:
                    otVar.f8829f = 0;
                    otVar.f8830g = 0;
                    otVar.f8831h = 1;
                    otVar.f8824a = new String[]{"com.syu.canbus"};
                    o1.h.f16860a.a(this.N, 1);
                    this.A = new p(this, runnableC0076f);
                    IntentFilter intentFilter2 = new IntentFilter();
                    intentFilter2.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
                    App.c().registerReceiver(this.A, intentFilter2);
                    j3();
                    break;
                case 22:
                case 23:
                    otVar.f8832i = 1;
                    break;
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                    o1.h.f16860a.a(this.N, 1);
                    this.A = new p(this, runnableC0076f);
                    IntentFilter intentFilter3 = new IntentFilter();
                    intentFilter3.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
                    App.c().registerReceiver(this.A, intentFilter3);
                    j3();
                    this.f8513a.f8832i = 1;
                    break;
            }
        } else {
            otVar.f8831h = 1;
        }
        int i3 = pt.f9195c;
        if (i3 == 0 || i3 == 2) {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
        }
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68, 67, 55, 56, 64};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2 = bArr[i2];
        boolean z2 = false;
        if (b2 == -111) {
            int i11 = i2 + 2;
            int i12 = bArr[i11] & 255;
            int i13 = this.f14069l;
            if (i13 != i12) {
                if (i12 != 0) {
                    if (y0.f.f18050i != 1) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    }
                } else if (i13 == 1 && i12 == 0 && y0.f.f18050i == 1) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                }
                st.z0(112, bArr[i11] & 255);
                this.f14069l = i12;
            }
            return;
        }
        if (b2 == -106) {
            switch (bArr[i2 + 2] & 255) {
                case 50:
                    int i14 = i2 + 3;
                    if (this.f14061h != (bArr[i14] & 255)) {
                        int i15 = bArr[i14] & 255;
                        this.f14061h = i15;
                        if (i15 == 1) {
                            if (!st.j0().equals("com.syu.carinfo.rzc.sanlin.RZCNissanRearYuleActi")) {
                                X3("com.syu.carinfo.rzc.sanlin.RZCNissanRearYuleActi");
                            }
                        } else if (st.j0().equals("com.syu.carinfo.rzc.sanlin.RZCNissanRearYuleActi")) {
                            o1.u.k();
                        }
                    }
                    st.z0(210, bArr[i14] & 255);
                    break;
                case 51:
                    st.z0(211, bArr[i2 + 3] & 255);
                    break;
                case 52:
                    st.z0(212, bArr[i2 + 3] & 255);
                    break;
                case 53:
                    st.z0(213, bArr[i2 + 3] & 255);
                    break;
                case 54:
                    st.z0(214, bArr[i2 + 3] & 255);
                    break;
                case 55:
                    st.z0(215, bArr[i2 + 3] & 255);
                    break;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 56) {
            int i16 = i2 + 6;
            st.z0(123, bArr[i16] & 255);
            int i17 = i2 + 7;
            st.z0(124, bArr[i17] & 255);
            int i18 = i2 + 8;
            st.z0(125, bArr[i18] & 255);
            int i19 = i2 + 9;
            st.z0(126, bArr[i19] & 255);
            int i20 = bArr[i16] & 255;
            int i21 = bArr[i17] & 255;
            int i22 = bArr[i18] & 255;
            int i23 = bArr[i19] & 255;
            o1.x[] xVarArr = pt.f9201f;
            o1.x.C(xVarArr, 1049, new int[]{8, ((i20 * 68) / 100) | GLES10.GL_MODULATE}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{8, ((i21 * 68) / 100) | GLES10.GL_TEXTURE_ENV_MODE}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{8, ((i22 * 68) / 100) | GLES10.GL_TEXTURE_ENV}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{8, ((i23 * 68) / 100) | 9216}, null, null);
            return;
        }
        if (b2 == 96) {
            if ((bArr[i2 + 2] & 255) == 48) {
                st.z0(150, bArr[i2 + 3] & 255);
                return;
            }
            return;
        }
        if (b2 == 125) {
            int i24 = bArr[i2 + 2] & 255;
            if (i24 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i25 = i2 + 3;
                    l0.c0.b((bArr[i25] >> 3) & 1, (bArr[i25] >> 4) & 1, 0);
                } else {
                    int i26 = i2 + 3;
                    l0.c0.a((bArr[i26] >> 3) & 1, (bArr[i26] >> 4) & 1, 0);
                }
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i2 + 3] & 255}, null, null);
                return;
            }
            if (i24 == 240) {
                st.z0(193, bArr[i2 + 3] & 255);
                st.z0(194, bArr[i2 + 4] & 255);
                st.z0(195, bArr[i2 + 5] & 255);
                st.z0(196, bArr[i2 + 6] & 255);
                st.z0(197, bArr[i2 + 7] & 255);
                st.z0(198, bArr[i2 + 8] & 255);
                return;
            }
            if (i24 == 3) {
                int i27 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i27);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i27}, null, null);
                return;
            }
            if (i24 == 4) {
                int i28 = (((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255)) / 10;
                o1.x[] xVarArr2 = pt.f9201f;
                o1.x.C(xVarArr2, 1049, new int[]{5, i28}, null, null);
                o1.x.C(xVarArr2, 1049, new int[]{20, ((bArr[i2 + 5] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255)}, null, null);
                o1.x.C(xVarArr2, 1049, new int[]{21, ((bArr[i2 + 10] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 8] & 255)}, null, null);
                o1.x.C(xVarArr2, 1049, new int[]{22, (bArr[i2 + 11] & 255) | ((bArr[i2 + 13] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280)}, null, null);
                return;
            }
            if (i24 == 5) {
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    int i29 = i2 + 3;
                    st.z0(2, (bArr[i29] >> 6) & 1);
                    st.z0(1, (bArr[i29] >> 7) & 1);
                } else {
                    int i30 = i2 + 3;
                    st.z0(1, (bArr[i30] >> 6) & 1);
                    st.z0(2, (bArr[i30] >> 7) & 1);
                }
                int i31 = i2 + 3;
                st.z0(3, (bArr[i31] >> 4) & 1);
                st.z0(4, (bArr[i31] >> 5) & 1);
                st.z0(5, (bArr[i31] >> 3) & 1);
                st.z0(0, (bArr[i31] >> 2) & 1);
                return;
            }
            if (i24 == 6) {
                o1.x[] xVarArr3 = pt.f9201f;
                int i32 = i2 + 3;
                o1.x.C(xVarArr3, 1049, new int[]{12, (bArr[i32] >> 6) & 1}, null, null);
                o1.x.C(xVarArr3, 1049, new int[]{3, (bArr[i32] >> 0) & 1}, null, null);
                o1.x.C(xVarArr3, 1049, new int[]{4, (bArr[i2 + 4] >> 0) & 15}, null, null);
                return;
            }
            if (i24 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f14079t = true;
                return;
            } else {
                if (i24 != 9) {
                    return;
                }
                o1.x.C(pt.f9201f, 1049, new int[]{2, (bArr[i2 + 4] & 255) - 40}, null, null);
                return;
            }
        }
        if (b2 == -109) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            byte b7 = bArr[i2 + 6];
            byte b8 = bArr[i2 + 7];
            byte b9 = bArr[i2 + 8];
            byte b10 = bArr[i2 + 9];
            byte b11 = bArr[i2 + 10];
            st.z0(113, b3);
            st.z0(108, b4);
            st.z0(109, b5);
            st.z0(110, b6);
            st.z0(111, b7);
            st.z0(103, b8);
            st.z0(104, b9);
            st.z0(105, b10);
            st.z0(106, b11);
            if (pt.a()) {
                f14044s0 = o0.a(b3 & 255, 0, 40);
                return;
            }
            return;
        }
        if (b2 == -108) {
            byte b12 = bArr[i2 + 2];
            byte b13 = bArr[i2 + 3];
            byte b14 = bArr[i2 + 4];
            byte b15 = bArr[i2 + 5];
            st.z0(98, b14 & 255);
            st.z0(99, b12 & 255);
            st.z0(100, b13 & 255);
            st.z0(101, b15 & 255);
            return;
        }
        if (b2 == 64) {
            d3(bArr[i2 + 2]);
            return;
        }
        if (b2 == 65) {
            int i33 = i2 + 2;
            st.z0(114, (bArr[i33] >> 7) & 1);
            st.z0(115, (bArr[i33] >> 6) & 1);
            st.z0(116, (bArr[i33] >> 5) & 1);
            st.z0(117, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(118, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(119, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            int i34 = i2 + 9;
            int i35 = i2 + 10;
            st.z0(120, ((bArr[i34] << 8) & 65280) | (bArr[i35] & 255));
            int i36 = ((bArr[i34] << 8) & 65280) | (bArr[i35] & 255);
            u0.d.B3((32768 & i36) != 0 ? 1000 - (65536 - i36) : i36 + 1000);
            st.z0(121, ((bArr[i2 + 11] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(122, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
            st.z0(152, bArr[i2 + 16] & 255);
            st.z0(153, bArr[i2 + 17] & 255);
            int i37 = i2 + 18;
            st.z0(156, bArr[i37] & 255);
            st.z0(154, 255 & bArr[i2 + 19]);
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                l0.c0.b((bArr[i37] >> 4) & 1, (bArr[i37] >> 5) & 1, 0);
                return;
            } else {
                l0.c0.a((bArr[i37] >> 4) & 1, (bArr[i37] >> 5) & 1, 0);
                return;
            }
        }
        switch (b2) {
            case 32:
                if (pt.a()) {
                    byte b16 = bArr[i2 + 2];
                    byte b17 = bArr[i2 + 3];
                    this.f14051c = b16 & 255;
                    int i38 = 0;
                    while (true) {
                        int[][] iArr = this.f14057f;
                        if (i38 < iArr.length) {
                            int i39 = this.f14051c;
                            if (i39 != iArr[i38][0]) {
                                i38++;
                            } else if (i39 != 0) {
                                this.f14049b = i38;
                            }
                        }
                    }
                    int i40 = this.f14053d;
                    int i41 = this.f14051c;
                    if (i40 != i41) {
                        if (i41 == 0 && ((i40 == 9 || i40 == 10 || i40 == 7) && this.f14065j > 0)) {
                            this.f14065j = -1;
                            l0.b0.o0(this.f14067k);
                            this.f14059g = false;
                        }
                        this.f14053d = this.f14051c;
                    }
                    int i42 = this.f14051c;
                    if (i42 != 7) {
                        if (i42 != 22) {
                            if (i42 == 9) {
                                if (this.f14063i != b17) {
                                    this.f14063i = b17;
                                    if (b17 == 1) {
                                        this.f14059g = false;
                                        this.f14065j = -1;
                                        l0.b0.o0(this.f14067k);
                                    } else if (b17 == 2) {
                                        this.f14065j = 25;
                                        l0.b0.a(this.f14067k);
                                    } else if (b17 == 0) {
                                        if (this.f14059g) {
                                            this.f14059g = false;
                                        } else if (h0.c.E == 4 || u0.i.l3().r3()) {
                                            l0.b0.l0(18, 0);
                                            l0.b0.l0(18, 1);
                                        } else {
                                            l0.b0.l0(13, 0);
                                            l0.b0.l0(13, 1);
                                        }
                                        this.f14065j = -1;
                                        l0.b0.o0(this.f14067k);
                                    }
                                }
                            } else if (i42 != 10) {
                                int i43 = b17 & 255;
                                if (i43 == 1) {
                                    int[][] iArr2 = this.f14057f;
                                    if (i38 < iArr2.length) {
                                        l0.b0.l0(iArr2[i38][1], 0);
                                    }
                                } else if (i43 == 0) {
                                    int i44 = this.f14049b;
                                    int[][] iArr3 = this.f14057f;
                                    if (i44 < iArr3.length && i44 != 255) {
                                        l0.b0.l0(iArr3[i44][1], 1);
                                    }
                                    this.f14049b = 255;
                                }
                            } else if (this.f14063i != b17) {
                                this.f14063i = b17;
                                if (b17 == 1) {
                                    this.f14059g = false;
                                    this.f14065j = -1;
                                    l0.b0.o0(this.f14067k);
                                } else if (b17 == 2) {
                                    this.f14065j = 25;
                                    l0.b0.a(this.f14067k);
                                } else if (b17 == 0) {
                                    if (this.f14059g) {
                                        this.f14059g = false;
                                    } else if (h0.c.E != 4) {
                                        l0.b0.l0(26, 0);
                                        l0.b0.l0(26, 1);
                                    } else {
                                        l0.b0.l0(18, 0);
                                        l0.b0.l0(18, 1);
                                    }
                                    this.f14065j = -1;
                                    l0.b0.o0(this.f14067k);
                                }
                            }
                            break;
                        } else if ((b17 & 255) == 1) {
                            switch (pt.f9191a) {
                                case WifiStateMachine.CMD_SET_COUNTRY_CODE /* 131152 */:
                                case 393296:
                                case 458832:
                                case 589904:
                                case 720976:
                                case 852048:
                                case 983120:
                                case 1114192:
                                case 1245264:
                                case 1376336:
                                    z.k.s(227, -57, 1, 1);
                                    break;
                                default:
                                    if (u0.b.D == 1) {
                                        l0.b0.l0(12, 0);
                                        l0.b0.l0(12, 1);
                                    } else {
                                        l0.b0.l0(29, 0);
                                        l0.b0.l0(29, 1);
                                    }
                                    break;
                            }
                        }
                    } else {
                        if (this.f14063i != b17) {
                            this.f14063i = b17;
                            if (b17 == 1) {
                                this.f14059g = false;
                                this.f14065j = -1;
                                l0.b0.o0(this.f14067k);
                            } else if (b17 == 2) {
                                this.f14065j = 25;
                                l0.b0.a(this.f14067k);
                            } else if (b17 == 0) {
                                if (this.f14059g) {
                                    this.f14059g = false;
                                } else {
                                    l0.b0.l0(2, 0);
                                    l0.b0.l0(2, 1);
                                }
                                this.f14065j = -1;
                                l0.b0.o0(this.f14067k);
                            }
                        }
                        break;
                    }
                }
                break;
            case 33:
                if (!h3()) {
                    int i45 = bArr[i2 + 2] & 255;
                    int i46 = bArr[i2 + 3] & 255;
                    int i47 = bArr[i2 + 6] & 255;
                    switch ((i45 >> 5) & 7) {
                        case 1:
                            i4 = 0;
                            i5 = 0;
                            i6 = 1;
                            break;
                        case 2:
                            i4 = 0;
                            i6 = 1;
                            i5 = i6;
                            break;
                        case 3:
                            i4 = 0;
                            i6 = 0;
                            i5 = 1;
                            break;
                        case 4:
                            i6 = 0;
                            i4 = 1;
                            i5 = 1;
                            break;
                        case 5:
                            i6 = 0;
                            i5 = 0;
                            i4 = 1;
                            break;
                        case 6:
                            i5 = 0;
                            i4 = 1;
                            i6 = 1;
                            break;
                        case 7:
                            i4 = 1;
                            i6 = i4;
                            i5 = i6;
                            break;
                        default:
                            i4 = 0;
                            i6 = i4;
                            i5 = i6;
                            break;
                    }
                    st.z0(18, i4);
                    st.z0(19, i6);
                    st.z0(20, i5);
                    st.z0(13, (i45 >> 4) & 1);
                    if (((i45 >> 3) & 1) != 0) {
                        st.z0(12, 0);
                    } else if (((i45 >> 2) & 1) != 0) {
                        st.z0(12, 1);
                    }
                    st.z0(11, (i45 >> 1) & 1);
                    st.z0(10, (i45 >> 0) & 1);
                    st.z0(21, (i46 >> 4) & 15);
                    st.z0(65, (i46 >> 2) & 1);
                    st.z0(16, (i46 >> 1) & 1);
                    st.z0(14, (i46 >> 0) & 1);
                    int i48 = i2 + 4;
                    int i49 = bArr[i48] & 255;
                    int i50 = i2 + 5;
                    int i51 = bArr[i50] & 255;
                    if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        i49 = bArr[i50] & 255;
                        i51 = bArr[i48] & 255;
                    }
                    int i52 = (i49 >> 2) & 63;
                    if (i52 == 0) {
                        st.z0(27, -1);
                    } else if (i52 <= 15) {
                        st.z0(27, -2);
                    } else if (i52 >= 49) {
                        st.z0(27, -3);
                    } else {
                        st.z0(27, i52);
                    }
                    int i53 = (i51 >> 2) & 63;
                    if (i53 == 0) {
                        st.z0(28, -1);
                    } else if (i53 <= 15) {
                        st.z0(28, -2);
                    } else if (i53 >= 49) {
                        st.z0(28, -3);
                    } else {
                        st.z0(28, i53);
                    }
                    st.z0(72, (bArr[i48] >> 1) & 1);
                    st.z0(76, (bArr[i48] >> 0) & 1);
                    st.z0(37, (bArr[i50] >> 1) & 1);
                    if (i47 != 0) {
                        if (i47 < 80) {
                            i7 = 400;
                            z2 = true;
                        } else {
                            i7 = -400;
                        }
                        u0.d.A3(z2 ? 1000 - i7 : i7 + 1000);
                    } else {
                        u0.d.A3(0);
                    }
                } else {
                    int i54 = i2 + 2;
                    st.z0(10, (bArr[i54] >> 7) & 1);
                    st.z0(11, (bArr[i54] >> 6) & 1);
                    st.z0(12, (bArr[i54] >> 5) & 1);
                    st.z0(53, (bArr[i54] >> 4) & 1);
                    st.z0(13, (bArr[i54] >> 3) & 1);
                    st.z0(62, (bArr[i54] >> 2) & 1);
                    st.z0(16, (bArr[i54] >> 1) & 1);
                    st.z0(65, (bArr[i54] >> 0) & 1);
                    int i55 = bArr[i2 + 3] & 255;
                    if (i55 != 0) {
                        if (i55 == 1) {
                            i8 = 0;
                            i10 = 1;
                        } else if (i55 == 2) {
                            i8 = 0;
                            i10 = 0;
                            i9 = 1;
                        } else if (i55 != 3) {
                            i8 = 0;
                            i10 = 0;
                        } else {
                            i10 = 0;
                            i8 = 1;
                            i9 = 1;
                        }
                        i9 = i10;
                    } else {
                        i8 = 0;
                        i9 = 0;
                        i10 = 1;
                    }
                    st.z0(18, i8);
                    st.z0(19, i10);
                    st.z0(20, i9);
                    st.z0(21, bArr[i2 + 4] & 255);
                    int i56 = i2 + 5;
                    int i57 = bArr[i56] & 255;
                    int i58 = i2 + 6;
                    int i59 = bArr[i58] & 255;
                    if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        i57 = bArr[i58] & 255;
                        i59 = bArr[i56] & 255;
                    }
                    if (i57 == 0) {
                        st.z0(27, -2);
                    } else if (i57 == 255) {
                        st.z0(27, -3);
                    } else if (i57 == 254) {
                        st.z0(27, -1);
                    } else {
                        st.z0(27, i57);
                    }
                    if (i59 == 0) {
                        st.z0(28, -2);
                    } else if (i59 == 255) {
                        st.z0(28, -3);
                    } else if (i59 == 254) {
                        st.z0(28, -1);
                    } else {
                        st.z0(28, i59);
                    }
                    int i60 = i2 + 7;
                    st.z0(29, (bArr[i60] >> 4) & 3);
                    st.z0(30, (bArr[i60] >> 0) & 3);
                    st.z0(31, (bArr[i60] >> 6) & 3);
                    st.z0(32, (bArr[i60] >> 2) & 3);
                    st.z0(66, (bArr[i2 + 10] >> 7) & 1);
                    int i61 = i2 + 8;
                    st.z0(127, (bArr[i61] >> 6) & 3);
                    st.z0(128, (bArr[i61] >> 4) & 3);
                    st.z0(129, (bArr[i61] >> 0) & 15);
                    int i62 = i2 + 9;
                    st.z0(130, (bArr[i62] >> 6) & 3);
                    st.z0(131, (bArr[i62] >> 4) & 3);
                    st.z0(132, (bArr[i62] >> 0) & 15);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.P0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.P0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.P0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.P0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i63 = i2 + 2;
                int i64 = bArr[i63] & 255;
                int i65 = i2 + 3;
                int i66 = bArr[i65] & 255;
                int i67 = i2 + 4;
                int i68 = bArr[i67] & 255;
                int i69 = i2 + 5;
                int i70 = bArr[i69] & 255;
                if (i64 == 0 && i66 == 0 && i68 == 0 && i70 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i64 || l0.c0.f13058h != i66 || l0.c0.f13059i != i68 || l0.c0.f13060j != i70) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                u0.d.D2(l0.c0.P0(bArr[i63] & 255));
                u0.d.E2(l0.c0.P0(bArr[i65] & 255));
                u0.d.F2(l0.c0.P0(bArr[i67] & 255));
                u0.d.G2(l0.c0.P0(bArr[i69] & 255));
                break;
            default:
                switch (b2) {
                    case 39:
                        int i71 = i2 + 2;
                        st.z0(146, (bArr[i71] >> 1) & 1);
                        st.z0(147, (bArr[i71] >> 0) & 1);
                        st.z0(148, ((bArr[i2 + 3] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(149, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
                        break;
                    case 40:
                        byte b18 = bArr[i2 + 2];
                        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                            st.z0(2, (b18 >> 6) & 1);
                            st.z0(1, (b18 >> 7) & 1);
                        } else {
                            st.z0(1, (b18 >> 6) & 1);
                            st.z0(2, (b18 >> 7) & 1);
                        }
                        st.z0(3, (b18 >> 4) & 1);
                        st.z0(4, (b18 >> 5) & 1);
                        st.z0(5, (b18 >> 3) & 1);
                        st.z0(0, (b18 >> 2) & 1);
                        break;
                    case 41:
                        if (h3()) {
                            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 1700);
                        } else if (!this.f14079t) {
                            st.l(bArr[i2 + 3], bArr[i2 + 2], false, 5400);
                        }
                        break;
                    default:
                        switch (b2) {
                            case 67:
                                if (h3()) {
                                    int i72 = i2 + 2;
                                    st.z0(133, (bArr[i72] >> 7) & 1);
                                    st.z0(134, (bArr[i72] >> 5) & 1);
                                    st.z0(135, (bArr[i72] >> 4) & 1);
                                    int i73 = i2 + 3;
                                    st.z0(136, (bArr[i73] >> 7) & 1);
                                    st.z0(137, (bArr[i73] >> 0) & 127);
                                    int i74 = i2 + 4;
                                    st.z0(138, (bArr[i74] >> 7) & 1);
                                    st.z0(139, (bArr[i74] >> 0) & 127);
                                    int i75 = i2 + 5;
                                    st.z0(140, (bArr[i75] >> 7) & 1);
                                    st.z0(141, (bArr[i75] >> 0) & 127);
                                    int i76 = i2 + 6;
                                    st.z0(142, (bArr[i76] >> 7) & 1);
                                    st.z0(143, (bArr[i76] >> 6) & 1);
                                    st.z0(144, (bArr[i76] >> 5) & 1);
                                    st.z0(145, (bArr[i76] >> 4) & 1);
                                }
                                break;
                            case 68:
                                st.y0(155, new String(bArr, i2 + 2, i3 - 2));
                                break;
                            case 69:
                                st.z0(199, bArr[i2 + 2] & 255);
                                st.z0(200, bArr[i2 + 3] & 255);
                                int i77 = i2 + 7;
                                st.z0(201, ((bArr[i2 + 4] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 5] << 8) & 65280) | (bArr[i77] & 255));
                                st.z0(202, ((bArr[i77] << 8) & 65280) | (bArr[i2 + 8] & 255));
                                st.z0(203, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
                                st.z0(204, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
                                st.z0(205, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
                                st.z0(206, ((bArr[i2 + 16] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 17] << 8) & 65280) | (bArr[i2 + 18] & 255));
                                st.z0(207, bArr[i2 + 19] & 3);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public final void V3(byte b2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        if (length > 29) {
            length = 29;
        }
        int i2 = length << 1;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            bArr[i4 + 1] = (byte) ((iCodePointAt >> 8) & 255);
            bArr[i4] = (byte) (iCodePointAt & 255);
        }
        int[] iArr = new int[(i2 & 255) + 4];
        iArr[0] = -29;
        iArr[1] = b2;
        iArr[2] = (byte) (i2 + 1);
        iArr[3] = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        z.k.s(iArr);
    }

    @Override // k0.nt
    public void W2() {
        this.f14074o.j();
        u0.c.f17381m.d(this.f14084y);
        l0.b0.p0(this.f14085z);
        st.r0(this.f14071m);
        o1.y yVar = y0.g.f18089d;
        yVar.d(this.f14073n);
        y0.g.f18090e.d(this.f14073n);
        w0.e.f17810a.d(this.f14071m);
        w0.e.f17814e.d(this.f14071m);
        u0.c.f17369a.d(this.f14071m);
        st.r0(this.Y);
        l0.b0.o0(this.f14070l0);
        st.r0(this.S);
        u0.c.f17383o.d(this.T);
        h0.d.f2525c.d(this.Z);
        h0.d.f2523a.d(this.Z);
        yVar.d(this.O);
        o1.h.f16860a.d(this.N);
        st.r0(this.f14082w);
    }

    public final void W3() {
        Z2(y0.f.f18032c);
        R2(null);
    }

    public final void X3(String str) {
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", str);
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(274857984);
        App.c().startActivity(intent);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 216) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    public void Y3(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (bArr[i2] != 85) {
            return;
        }
        byte b2 = bArr[i2 + 2];
        byte b3 = bArr[i2 + 3];
        byte b4 = bArr[i2 + 4];
        byte b5 = bArr[i2 + 5];
        byte b6 = bArr[i2 + 6];
        byte b7 = bArr[i2 + 7];
        byte b8 = bArr[i2 + 8];
        int i7 = b2 & 255;
        if (i7 == 16) {
            st.z0(27, -2);
        } else if (i7 == 80) {
            st.z0(27, -3);
        } else if (i7 > 16 && i7 < 80) {
            st.z0(27, i7);
        }
        int i8 = b3 & 255;
        if (i8 == 16) {
            st.z0(28, -2);
        } else if (i8 == 80) {
            st.z0(28, -3);
        } else if (i8 > 16 && i8 < 80) {
            st.z0(28, i8);
        }
        st.z0(21, b4 & DhcpPacket.DHCP_DOMAIN_NAME & 255);
        switch ((b4 >> 4) & 15) {
            case 1:
                i5 = 0;
                i6 = 0;
                i4 = 1;
                break;
            case 2:
                i6 = 0;
                i4 = 1;
                i5 = 1;
                break;
            case 3:
                i4 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 4:
                i4 = 0;
                i5 = 1;
                i6 = i5;
                break;
            case 5:
                i5 = 0;
                i4 = 1;
                i6 = 1;
                break;
            case 6:
                i4 = 0;
                i5 = 0;
                i6 = 1;
                break;
            case 7:
                i4 = 1;
                i5 = i4;
                i6 = i5;
                break;
            default:
                i4 = 0;
                i5 = i4;
                i6 = i5;
                break;
        }
        st.z0(19, i4);
        st.z0(20, i5);
        st.z0(18, i6);
        st.z0(29, b5 & 3);
        st.z0(31, (b5 >> 2) & 3);
        st.z0(30, (b5 >> 4) & 3);
        st.z0(32, (b5 >> 6) & 3);
        st.z0(13, b6 & 1);
        st.z0(11, (b6 >> 1) & 1);
        st.z0(14, (b6 >> 2) & 1);
        st.z0(53, (b6 >> 4) & 1);
        st.z0(65, (b6 >> 5) & 1);
        st.z0(38, (b6 >> 6) & 1);
        st.z0(15, (b6 >> 7) & 1);
        st.z0(12, (b7 >> 0) & 3);
        st.z0(67, (b7 >> 3) & 1);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 111) {
            if (T2(iArr, 2)) {
                z.k.s(227, 239, 8, 125, 240, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            }
            return;
        }
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 1, 1);
            return;
        }
        switch (i2) {
            case 0:
                if (T2(iArr, 2)) {
                    if (iArr[0] != 49) {
                        z.k.s(227, 131, 2, iArr[0], iArr[1]);
                    } else {
                        a4(iArr[1]);
                    }
                }
                break;
            case 1:
                f4(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f14056e0[this.f14058f0 % 2], 37, 2, -86, 0});
                f4(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f14056e0[this.f14058f0 % 2], 37, 2, -86, 0});
                f4(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f14056e0[this.f14058f0 % 2], 37, 2, -86, 0});
                break;
            case 2:
                z.k.s(227, -31, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
                break;
            case 3:
                z.k.s(227, -31, 2, iArr[0], iArr[1]);
                break;
            case 4:
                if (iArr[0] == 34) {
                    c4(iArr[1]);
                } else if (iArr[0] != 35) {
                    z.k.s(227, -112, 2, iArr[0], iArr[1]);
                } else {
                    b4(iArr[1]);
                }
                break;
            case 5:
                z.k.s(227, -32, 2, iArr[0], iArr[1]);
                break;
            case 6:
                Z3(iArr[0]);
                this.f14081v = true;
                break;
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14045t0 = f14046u0[o0.a(i2, 0, 36)];
        }
    }

    public final void Z3(int i2) {
        f14042q0 = i2;
        z.k.s(227, -30, 2, 0, i2);
        st.z0(188, f14042q0);
        int iB = this.f14074o.b(4, 0);
        int i3 = f14042q0;
        if (iB != i3) {
            this.f14074o.g(4, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[4] = 1;
            } else if (i6 == 65537) {
                iArr[4] = 2;
            } else if (i6 == 65538) {
                iArr[4] = 0;
            } else if (i6 == 0) {
                iArr[4] = 17;
            } else if (i6 == 1) {
                iArr[4] = 18;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            int i7 = i5 % 6;
            if (i7 != 0 || i5 == 0) {
                iArr[7] = i7;
            } else {
                iArr[7] = 6;
            }
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 == 3) {
            int i8 = u0.b.u3;
            iArr[4] = i8 & 255;
            iArr[5] = (i8 >> 8) & 255;
            int i9 = u0.b.v3;
            iArr[6] = i9 & 255;
            iArr[7] = (i9 >> 8) & 255;
            int i10 = u0.b.w3;
            iArr[8] = i10 / 60;
            iArr[9] = i10 % 60;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i11 = u0.b.u3;
                iArr[4] = i11 & 255;
                iArr[5] = (i11 >> 8) & 255;
                int i12 = u0.b.v3;
                iArr[6] = i12 & 255;
                iArr[7] = (i12 >> 8) & 255;
                int i13 = u0.b.w3;
                iArr[8] = i13 / 60;
                iArr[9] = i13 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i14 = o0.e.f16789r;
            iArr[7] = i14 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i14 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i14 % 60;
        } else {
            int i15 = o0.e.C;
            iArr[4] = i15 & 255;
            iArr[5] = (i15 >> 8) & 255;
            int i16 = o0.e.B;
            iArr[6] = i16 & 255;
            iArr[7] = (i16 >> 8) & 255;
            int i17 = o0.e.f16789r;
            iArr[8] = i17 / 60;
            iArr[9] = i17 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i18 = i2 + 1;
            iArr2[i18] = iArr[i2];
            i2 = i18;
        }
        z.k.s(iArr2);
    }

    public final void a4(int i2) {
        f14039n0 = i2;
        st.z0(107, i2);
        int iB = this.f14074o.b(1, 0);
        int i3 = f14039n0;
        if (iB != i3) {
            this.f14074o.g(1, i3);
        }
        z.k.s(227, 131, 2, 49, f14039n0);
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length - 1;
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f14062h0 + bArr.length > 1024) {
            this.f14062h0 = 0;
            this.f14064i0 = 0;
            this.f14066j0 = 0;
        }
        System.arraycopy(bArr, 0, this.f14060g0, this.f14062h0, bArr.length);
        int length2 = this.f14062h0 + bArr.length;
        this.f14062h0 = length2;
        int i6 = this.f14066j0;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f14060g0[1];
            int i7 = 2;
            while (true) {
                i4 = this.f14066j0;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f14060g0[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f14060g0;
            if (b3 == bArr2[i4]) {
                Y3(bArr2, 1, bArr2[2] + 2);
                this.f14064i0 = this.f14066j0 + 1;
            } else {
                this.f14064i0 = 2;
            }
            this.f14066j0 = 0;
        }
        int i8 = this.f14062h0 - 2;
        while (true) {
            i2 = this.f14064i0;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f14060g0;
            if (bArr3[i2] == 46) {
                if (this.f14066j0 > 512) {
                    this.f14066j0 = 0;
                } else {
                    int i9 = bArr3[i2 + 2] + i2 + 3;
                    this.f14066j0 = i9;
                    if (i9 >= this.f14062h0) {
                        this.f14066j0 = i9 - i2;
                        break;
                    }
                    byte b4 = bArr3[i2 + 1];
                    int i10 = i2 + 2;
                    while (true) {
                        i3 = this.f14066j0;
                        if (i10 >= i3) {
                            break;
                        }
                        b4 = (byte) (b4 + this.f14060g0[i10]);
                        i10++;
                    }
                    byte b5 = (byte) (b4 ^ 255);
                    byte[] bArr4 = this.f14060g0;
                    if (b5 == bArr4[i3]) {
                        int i11 = this.f14064i0;
                        Y3(bArr4, i11 + 1, bArr4[i11 + 2] + 2);
                        this.f14064i0 = this.f14066j0;
                    } else {
                        this.f14064i0++;
                    }
                    this.f14066j0 = 0;
                }
            }
            this.f14064i0++;
        }
        if (i2 != 0) {
            int i12 = this.f14062h0 - i2;
            this.f14062h0 = i12;
            if (i12 != 0) {
                byte[] bArr5 = this.f14060g0;
                System.arraycopy(bArr5, i2, bArr5, 0, i12);
            }
            this.f14064i0 = 0;
        }
    }

    public final void b3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                iArr[3] = 1;
                break;
            case 2:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 3:
                iArr[2] = 11;
                iArr[3] = 16;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2 || i2 == 3) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 48;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 9:
            case 10:
                iArr[2] = 8;
                iArr[3] = 255;
                break;
            default:
                int i3 = u0.b.f17301a0;
                if (i3 == 0) {
                    iArr[2] = 0;
                    iArr[3] = 0;
                } else if (i3 == 1) {
                    iArr[2] = 7;
                    iArr[3] = 48;
                }
                break;
        }
        if (s0.m("sys.carlink.type", 0) <= 0 || !o1.u.S("com.syu.carlink")) {
            return;
        }
        iArr[2] = 18;
        iArr[3] = 0;
    }

    public final void b4(int i2) {
        f14040o0 = i2;
        z.k.s(227, -112, 2, 35, i2);
        st.z0(181, f14040o0);
        int iB = this.f14074o.b(2, 0);
        int i3 = f14040o0;
        if (iB != i3) {
            this.f14074o.g(2, i3);
        }
    }

    public final void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = 128;
        }
        if (y0.f.C0 > 36) {
            iArr[2] = 36;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public final void c4(int i2) {
        f14041p0 = i2;
        z.k.s(227, -112, 2, 34, i2);
        st.z0(182, f14041p0);
        int iB = this.f14074o.b(3, 0);
        int i3 = f14041p0;
        if (iB != i3) {
            this.f14074o.g(3, i3);
        }
    }

    public final void d3(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 9:
                if (u0.b.D != 1) {
                    l0.b0.l0(24, 0);
                    l0.b0.l0(24, 1);
                } else if (i2 == 1) {
                    l0.b0.l0(75, 0);
                    l0.b0.l0(75, 1);
                } else if (i2 == 2) {
                    l0.b0.l0(74, 0);
                    l0.b0.l0(74, 1);
                } else if (i2 == 3) {
                    l0.b0.l0(74, 0);
                    l0.b0.l0(74, 1);
                } else if (i2 == 9) {
                    l0.b0.l0(74, 0);
                    l0.b0.l0(74, 1);
                }
                break;
            case 4:
                l0.b0.l0(22, 0);
                l0.b0.l0(22, 1);
                break;
            case 5:
            case 6:
            case 10:
                l0.b0.l0(54, 0);
                l0.b0.l0(54, 1);
                break;
            case 7:
                l0.b0.l0(76, 0);
                l0.b0.l0(76, 1);
                break;
            case 8:
                l0.b0.l0(53, 0);
                l0.b0.l0(53, 1);
                break;
            case 11:
                l0.b0.l0(5, 0);
                l0.b0.l0(5, 1);
                break;
            case 12:
                if (!o1.u.S("com.syu.carlink")) {
                    o1.u.g("com.syu.carlink");
                }
                break;
        }
    }

    public final synchronized void d4() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14044s0;
        int i3 = f14045t0;
        if (i2 < i3) {
            U3(33, 33);
        } else if (i2 > i3) {
            U3(33, 49);
        }
    }

    public final void e3(int i2) {
        Z0(1, new int[]{i2}, null, null);
    }

    public final void e4(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (byte) i2;
        iArr[4] = 1;
        if (i2 == 1) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                iArr[5 + i3] = (byte) charArray[i3];
            }
        }
        z.k.s(iArr);
    }

    public final void f3(int i2, int i3) {
        z.k.s(227, 2, 224, (byte) i2, (byte) i3);
    }

    public final int g3(int i2) {
        if (i2 > 360) {
            i2 %= MediaProperties.HEIGHT_360;
        }
        if (i2 < 0) {
            i2 = 360 - Math.abs(i2 % MediaProperties.HEIGHT_360);
        }
        double d2 = i2;
        if ((d2 <= 22.5d && i2 >= 0) || (d2 >= 337.5d && i2 <= 360)) {
            return 1;
        }
        if (d2 > 22.5d && d2 < 67.5d) {
            return 2;
        }
        if (d2 >= 67.5d && d2 <= 112.5d) {
            return 3;
        }
        if (d2 > 112.5d && d2 < 157.5d) {
            return 4;
        }
        if (d2 >= 157.5d && d2 <= 202.5d) {
            return 5;
        }
        if (d2 > 202.5d && d2 < 247.5d) {
            return 6;
        }
        if (d2 < 247.5d || d2 > 292.5d) {
            return (d2 <= 292.5d || d2 >= 337.5d) ? 15 : 8;
        }
        return 7;
    }

    public final boolean h3() {
        switch (pt.f9195c) {
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
                return true;
            case 22:
            case 23:
            default:
                return false;
        }
    }

    public final void i3(String str) {
        if (str == null) {
            str = " ";
        }
        try {
            byte[] bytes = str.getBytes("GB2312");
            int length = bytes.length;
            int[] iArr = new int[length + 4];
            iArr[0] = -29;
            iArr[1] = -54;
            iArr[2] = bytes.length + 1;
            iArr[3] = 2;
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2 + 4] = bytes[i2];
            }
            z.k.s(iArr);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void init() {
        f14047v0.f(33, new o(33, 100));
    }

    public final void j3() {
        int i2 = this.I;
        if (i2 > 0) {
            int[] iArr = f14043r0;
            if (i2 >= iArr.length) {
                return;
            }
            int i3 = this.E;
            z.k.s(227, 201, 6, this.K, this.M, i3 & 255, (i3 >> 8) & 255, (i3 >> 16) & 255, iArr[i2]);
        }
    }
}
