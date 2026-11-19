package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class as extends nt {
    public static int I = 255;
    public static int J = 0;
    public static int K = 20;
    public static int L = 30;
    public static int M;
    public static int N;
    public static int O;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3470i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3463b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3464c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3465d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3466e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3467f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3468g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3469h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3471j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[][] f3472k = {new int[]{0, -1}, new int[]{1, 34}, new int[]{2, 35}, new int[]{3, 32}, new int[]{4, 33}, new int[]{5, 82}, new int[]{6, 81}, new int[]{7, 80}, new int[]{8, 5}, new int[]{9, 54}, new int[]{10, -1}, new int[]{11, 18}, new int[]{12, 6}, new int[]{13, 55}, new int[]{14, 1}, new int[]{15, 38}, new int[]{16, 2}, new int[]{17, 18}, new int[]{18, 26}, new int[]{19, 50}, new int[]{20, 13}, new int[]{23, 3}, new int[]{24, 4}, new int[]{25, 16}, new int[]{26, 0}, new int[]{27, -1}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3473l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f3474m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3475n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f3476o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f3477p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3478q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f3479r = new g();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f3480s = new h();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3481t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f3482u = new i();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3483v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3484w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3485x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3486y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3487z = 10;
    public final int A = 11;
    public final int B = 15;
    public final int C = 23;
    public final int D = 25;
    public o1.g0 E = new o1.g0(getClass().getSimpleName(), 32);
    public int F = 0;
    public Runnable G = new j();
    public Runnable H = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            as asVar = as.this;
            int i2 = asVar.F - 1;
            asVar.F = i2;
            if (i2 <= 0) {
                l0.b0.p0(asVar.H);
                as.this.F = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 48, 0);
                z.k.s(227, 144, 2, 56, 0);
                z.k.s(227, 144, 2, 53, 0);
                if ((st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) && SystemProperties.getBoolean("persist.lsec.c8918L.dual_port", true)) {
                    SystemProperties.set("persist.lsec.c8918L.dual_port", "false");
                }
                as asVar2 = as.this;
                asVar2.o3(asVar2.E.b(10, 20));
                as asVar3 = as.this;
                asVar3.l3(asVar3.E.b(11, 36));
                as asVar4 = as.this;
                asVar4.p3(asVar4.E.b(15, 0));
                as asVar5 = as.this;
                asVar5.m3(asVar5.E.b(23, 0));
                as asVar6 = as.this;
                asVar6.n3(asVar6.E.b(25, 0));
                if (o1.u.S(a.b.Q) || u0.b.D == 13) {
                    return;
                }
                a.f.p().t(LogType.CANBUS, "HandlerSound.volSrcCmd 3333333  = " + as.L + "----DataMain.sAppId = " + u0.b.D);
                y0.h.u0(as.L);
                z.k.s(227, 192, 2, 1, 0);
            }
        }
    }

    public class b implements o1.p {
        public b() {
        }

        @Override // o1.p
        public void d(Object obj) {
            as asVar = as.this;
            int i2 = asVar.f3483v;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                asVar.f3483v = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    asVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (asVar.f3485x) {
                    asVar.a3(false);
                }
            }
        }
    }

    public class c implements o1.p {
        public c() {
        }

        @Override // o1.p
        public void d(Object obj) {
            as asVar = as.this;
            int i2 = asVar.f3483v;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                asVar.f3483v = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    asVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (asVar.f3485x) {
                    asVar.a3(false);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17361w;
            if (i2 == 0) {
                st.z0(99, 0);
            } else {
                if (i2 != 1) {
                    return;
                }
                st.z0(99, 1);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17352r0 == 0) {
                as asVar = as.this;
                int i2 = asVar.f3464c;
                if (i2 >= 0) {
                    asVar.f3464c = i2 - 1;
                }
                if (asVar.f3464c == 0 && (asVar.f3463b == 1 || asVar.f3465d == 1 || as.J == 1)) {
                    st.z0(117, 1);
                    if (!o1.u.a0()) {
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                        float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                        as.this.f3469h = y0.f.f18032c;
                        y0.h.t0((int) f2);
                        as.this.f3467f = true;
                    }
                    u0.d.C2(0);
                }
            }
            as asVar2 = as.this;
            int i3 = asVar2.f3478q;
            if (i3 > 0) {
                int i4 = i3 - 1;
                asVar2.f3478q = i4;
                if (i4 == 0 && u0.b.D != 13) {
                    y0.h.u0(as.L);
                    as asVar3 = as.this;
                    if (asVar3.f3485x) {
                        asVar3.a3(false);
                    }
                }
            }
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                as asVar4 = as.this;
                int i5 = asVar4.f3475n + 1;
                asVar4.f3475n = i5;
                if (i5 >= 2) {
                    z.k.s(227, 144, 2, 41, 0);
                    as.this.f3475n = 0;
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    as.this.a3(true);
                } else {
                    as.this.a3(false);
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = as.I;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    if (as.I == 13) {
                        y0.h.u0(as.L);
                    }
                    as asVar = as.this;
                    if (asVar.f3485x) {
                        asVar.a3(false);
                    }
                }
                as.I = u0.b.D;
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = as.J;
            int i3 = pt.Q;
            if (i2 != i3) {
                as.J = i3;
                if (u0.b.f17352r0 == 0) {
                    int i4 = as.J;
                    if (i4 == 1) {
                        as.this.f3464c = 5;
                        return;
                    }
                    if (i4 == 0) {
                        if (as.this.f3467f && o1.u.a0()) {
                            o1.u.k();
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                            y0.h.t0(as.this.f3469h);
                            a.f.p().t(LogType.CANBUS, "Out iJumppage = " + as.this.f3467f + " ----JumpPage.isCarUiTop() = " + o1.u.a0());
                        }
                        as.this.f3467f = false;
                    }
                }
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            as.this.f3481t = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0);
            if (u0.b.D == 13) {
                as.this.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            as asVar = as.this;
            if (asVar.f3485x) {
                asVar.a3(false);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = SystemProperties.get("ro.fyt.platform", ProxyProperties.LOCAL_EXCL_LIST);
            if ("6521".equals(str)) {
                ToolsJni.cmd_31_fan_en(0);
            } else if ("6316".equals(str) || "6312".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(13, 0);
            } else if ("6315".equals(str) || "6318".equals(str) || "6319".equals(str)) {
                ToolsJni.cmd_251_Normal_Io_Set(14, 0);
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(5, 0);
            }
            l0.b0.b(as.this.H);
            as.this.F = 5;
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.E.a();
        u0.c.f17381m.a(this.G, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        y0.g.f18105t.a(this.f3482u, 1);
        y0.g.f18096k.a(new b());
        h0.d.f2523a.a(this.f3477p, 1);
        u0.c.f17369a.a(this.f3479r, 1);
        qt.f9703d.a(this.f3480s, 1);
        l0.b0.a(this.f3476o);
        u0.c.f17394z.a(this.f3474m, 1);
        if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
            if (g.f.n(11)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) != 4) {
                    SystemProperties.set("sys.fyt.cvbs_0.bus_width", "4");
                    st.s0();
                }
                if (SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                    return;
                }
                SystemProperties.set("persist.lesc.customer_platform", "8918L");
                st.s0();
                return;
            }
            if (g.f.n(13)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) != 4) {
                    SystemProperties.set("sys.fyt.cvbs_2.bus_width", "4");
                    st.s0();
                }
                if (SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                    return;
                }
                SystemProperties.set("persist.lesc.customer_platform", "8918L");
                st.s0();
            }
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 41) {
                st.j(bArr[i2 + 3], 0, (bArr[i2 + 2] & 1) == 1 ? 0 : 1, 50);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 53) {
                int i4 = i2 + 2;
                st.z0(98, (bArr[i4] >> 2) & 1);
                st.z0(99, (bArr[i4] >> 3) & 1);
                st.z0(100, (bArr[i4] >> 4) & 1);
                st.z0(101, (bArr[i4] >> 5) & 1);
                l0.c0.N1((bArr[i4] >> 5) & 1, (bArr[i4] >> 4) & 1, 0);
                st.z0(107, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(106, (bArr[i2 + 14] & 255) | ((bArr[i2 + 13] << 8) & 65280));
                return;
            }
            if (b2 == 56) {
                st.z0(112, bArr[i2 + 3] & 255);
                st.z0(116, bArr[i2 + 4] & 255);
                return;
            }
            switch (b2) {
                case 34:
                    u0.d.R2(l0.c0.b1(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.b1(bArr[i2 + 5] & 255));
                    break;
                case 35:
                    int i5 = i2 + 2;
                    int i6 = bArr[i5] & 255;
                    int i7 = i2 + 3;
                    int i8 = bArr[i7] & 255;
                    int i9 = i2 + 4;
                    int i10 = bArr[i9] & 255;
                    int i11 = i2 + 5;
                    int i12 = bArr[i11] & 255;
                    if (i6 == 0 && i8 == 0 && i10 == 0 && i12 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i6 || l0.c0.f13058h != i8 || l0.c0.f13059i != i10 || l0.c0.f13060j != i12) && this.f3466e == 1 && this.f3463b == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 8;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i6;
                    l0.c0.f13058h = i8;
                    l0.c0.f13059i = i10;
                    l0.c0.f13060j = i12;
                    u0.d.D2(l0.c0.b1(bArr[i5] & 255));
                    u0.d.E2(l0.c0.E0(bArr[i7] & 255));
                    u0.d.F2(l0.c0.E0(bArr[i9] & 255));
                    u0.d.G2(l0.c0.b1(bArr[i11] & 255));
                    break;
                case 36:
                    byte b3 = bArr[i2 + 2];
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(2, (b3 >> 6) & 1);
                        st.z0(1, (b3 >> 7) & 1);
                    } else {
                        st.z0(2, (b3 >> 7) & 1);
                        st.z0(1, (b3 >> 6) & 1);
                    }
                    st.z0(4, (b3 >> 5) & 1);
                    st.z0(3, (b3 >> 4) & 1);
                    st.z0(5, (b3 >> 3) & 1);
                    st.z0(0, (b3 >> 2) & 1);
                    int i13 = i2 + 3;
                    st.z0(102, (bArr[i13] >> 5) & 1);
                    st.z0(104, (bArr[i13] >> 3) & 1);
                    if (this.f3463b != ((bArr[i13] >> 2) & 1) || this.f3465d != ((bArr[i13] >> 6) & 1)) {
                        int i14 = (bArr[i13] >> 2) & 1;
                        this.f3463b = i14;
                        int i15 = (bArr[i13] >> 6) & 1;
                        this.f3465d = i15;
                        if (u0.b.f17352r0 == 0) {
                            if (i14 == 1 || i15 == 1) {
                                this.f3464c = 5;
                            } else if (i14 == 0 && i15 == 0) {
                                if (this.f3467f && o1.u.a0()) {
                                    o1.u.k();
                                    a.i.a0(350L);
                                    SystemProperties.set("persist.lesc.video.ignore", "false");
                                    y0.h.t0(this.f3469h);
                                    a.f.p().t(LogType.CANBUS, "Out iJumppage = " + this.f3467f + " ----JumpPage.isCarUiTop() = " + o1.u.a0());
                                }
                                this.f3467f = false;
                            }
                        }
                    }
                    if (this.f3466e != ((bArr[i13] >> 7) & 1)) {
                        int i16 = (bArr[i13] >> 7) & 1;
                        this.f3466e = i16;
                        if (i16 == 1 && this.f3463b == 0 && this.F == 6) {
                            if (O != 1) {
                                u0.d.C2(1);
                            } else if (!o1.u.a0()) {
                                this.f3468g = true;
                                o1.u.z();
                            }
                        } else if (O != 1) {
                            u0.d.C2(0);
                        } else {
                            if (this.f3468g && o1.u.a0()) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                            this.f3468g = false;
                        }
                    }
                    break;
            }
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f3471j = b4 & 255;
        int i17 = 0;
        while (true) {
            iArr = this.f3472k;
            if (i17 >= iArr.length) {
                break;
            }
            int i18 = this.f3471j;
            if (i18 == iArr[i17][0]) {
                if (i18 == 0) {
                    break;
                }
                this.f3470i = i17;
                break;
            }
            i17++;
        }
        int i19 = this.f3471j;
        if (i19 == 8) {
            if (this.f3473l != b5) {
                if (o1.u.S(a.b.Q)) {
                    if (b5 == 2 && this.f3473l == 1 && this.f3463b == 0 && this.f3465d == 0) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                    }
                } else if (b5 == 2 && this.f3473l == 1) {
                    o1.u.z();
                } else if (b5 == 0 && this.f3473l == 1) {
                    l0.b0.l0(5, 0);
                    l0.b0.l0(5, 1);
                }
                this.f3473l = b5;
            }
            return;
        }
        if (i19 == 10) {
            if ((b5 & 255) != 1 || o1.u.S(a.b.Q)) {
                return;
            }
            o1.u.z();
            return;
        }
        if (i19 == 26) {
            if (M == 1 && (b5 & 255) == 1) {
                l0.b0.l0(12, 0);
                l0.b0.l0(12, 1);
                return;
            }
            return;
        }
        if (i19 == 21) {
            if (M == 1 && (b5 & 255) == 1) {
                l0.b0.l0(7, 0);
                l0.b0.l0(7, 1);
                return;
            }
            return;
        }
        if (i19 == 22) {
            if (M == 1 && (b5 & 255) == 1) {
                l0.b0.l0(8, 0);
                l0.b0.l0(8, 1);
                return;
            }
            return;
        }
        switch (i19) {
            case 12:
                if (this.f3473l != b5) {
                    if (o1.u.S(a.b.Q)) {
                        if (b5 == 2 && this.f3473l == 1 && this.f3463b == 0 && this.f3465d == 0) {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                        }
                    } else if (b5 == 2 && this.f3473l == 1) {
                        o1.u.z();
                    } else if (b5 == 0 && this.f3473l == 1) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    }
                    this.f3473l = b5;
                }
                break;
            case 13:
                if ((b5 & 255) == 1 && !o1.u.S(a.b.Q)) {
                    l0.b0.l0(55, 0);
                    l0.b0.l0(55, 1);
                    break;
                }
                break;
            case 14:
                if ((b5 & 255) == 1 && !o1.u.S(a.b.Q)) {
                    l0.b0.l0(1, 0);
                    l0.b0.l0(1, 1);
                    break;
                }
                break;
            case 15:
                if ((b5 & 255) == 1 && !o1.u.S(a.b.Q)) {
                    l0.b0.l0(38, 0);
                    l0.b0.l0(38, 1);
                    break;
                }
                break;
            case 16:
                if (this.f3473l != b5) {
                    if (o1.u.S(a.b.Q)) {
                        if (b5 == 2 && this.f3473l == 1 && this.f3463b == 0 && this.f3465d == 0) {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                        }
                    } else if (b5 == 2 && this.f3473l == 1) {
                        o1.u.z();
                    }
                    this.f3473l = b5;
                }
                break;
            default:
                int i20 = b5 & 255;
                if (i20 != 1) {
                    if (i20 == 0) {
                        int i21 = this.f3470i;
                        if (i21 < iArr.length && i21 != 255) {
                            l0.b0.l0(iArr[i21][1], 1);
                        }
                        this.f3470i = 255;
                    }
                } else if (i17 < iArr.length) {
                    l0.b0.l0(iArr[i17][1], 0);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.E.j();
        u0.c.f17381m.d(this.G);
        l0.b0.p0(this.H);
        y0.g.f18105t.d(this.f3482u);
        h0.d.f2523a.d(this.f3477p);
        u0.c.f17369a.d(this.f3479r);
        l0.b0.o0(this.f3476o);
        u0.c.f17394z.d(this.f3474m);
        qt.f9703d.d(this.f3480s);
        if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
            if (!SystemProperties.getBoolean("persist.lsec.c8918L.dual_port", true)) {
                SystemProperties.set("persist.lsec.c8918L.dual_port", "true");
                st.s0();
            }
            if (g.f.n(11)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) != 4) {
                    SystemProperties.set("sys.fyt.cvbs_0.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                }
                if (SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                    SystemProperties.set("persist.lesc.customer_platform", "8918");
                    st.s0();
                }
            } else if (g.f.n(13)) {
                if (SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) == 4) {
                    SystemProperties.set("sys.fyt.cvbs_2.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                    st.s0();
                }
                if (SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                    SystemProperties.set("persist.lesc.customer_platform", "8918");
                    st.s0();
                }
            }
        }
        y0.g.f18096k.d(new c());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 118) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            if (i2 == 1) {
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                return;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    z.k.s(227, 200, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                    return;
                } else {
                    if (i2 == 6 && pt.U == 1) {
                        o1.x.x(pt.f9201f, 1001, iArr[0]);
                        return;
                    }
                    return;
                }
            }
            if (iArr[0] == 0) {
                if (!SystemProperties.getBoolean("persist.lesc.video.ignore", false)) {
                    y0.h.u0(K);
                }
                int i3 = h0.c.E;
                if ((i3 == 3 || i3 == 4 || i3 == 5) && !this.f3485x) {
                    a3(true);
                }
            } else {
                this.f3478q = 15;
            }
            if (iArr[0] != 1 || (l0.c0.f13070t == 0 && l0.c0.f13068r == 0 && l0.c0.f13072v == 0 && !l0.c0.f13067q)) {
                z.k.s(227, 192, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if ((iArr[0] & 255) == 253) {
            o3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 252) {
            l3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 247) {
            p3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 244) {
            m3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 243) {
            return;
        }
        if ((iArr[0] & 255) == 242) {
            n3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) != 5) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        SystemProperties.set("persist.sys.lzmazdtype", ProxyProperties.LOCAL_EXCL_LIST + iArr[1]);
        z.k.s(227, 198, 2, iArr[0], iArr[1]);
    }

    public final void a3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.f3485x);
        if (this.f3485x == z2) {
            return;
        }
        this.f3485x = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f3485x);
        String str = SystemProperties.get("ro.fyt.platform", ProxyProperties.LOCAL_EXCL_LIST);
        if ("6521".equals(str)) {
            if (z2) {
                ToolsJni.cmd_31_fan_en(1);
                return;
            } else {
                ToolsJni.cmd_31_fan_en(0);
                return;
            }
        }
        if ("6316".equals(str) || "6312".equals(str)) {
            if (z2) {
                ToolsJni.cmd_251_Normal_Io_Set(13, 1);
                return;
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(13, 0);
                return;
            }
        }
        if ("6315".equals(str) || "6318".equals(str) || "6319".equals(str)) {
            if (z2) {
                ToolsJni.cmd_251_Normal_Io_Set(14, 1);
                return;
            } else {
                ToolsJni.cmd_251_Normal_Io_Set(14, 0);
                return;
            }
        }
        if (z2) {
            ToolsJni.cmd_251_Normal_Io_Set(5, 1);
        } else {
            ToolsJni.cmd_251_Normal_Io_Set(5, 0);
        }
    }

    public final void l3(int i2) {
        st.z0(110, i2);
        L = i2;
        int iB = this.E.b(11, 36);
        int i3 = L;
        if (iB != i3) {
            this.E.g(11, i3);
        }
    }

    public final void m3(int i2) {
        st.z0(113, i2);
        N = i2;
        if (this.E.b(23, 0) != N) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(N)));
            this.E.g(23, N);
        }
    }

    public final void n3(int i2) {
        st.z0(114, i2);
        O = i2;
        int iB = this.E.b(25, 0);
        int i3 = O;
        if (iB != i3) {
            this.E.g(25, i3);
        }
    }

    public final void o3(int i2) {
        st.z0(109, i2);
        K = i2;
        int iB = this.E.b(10, 20);
        int i3 = K;
        if (iB != i3) {
            this.E.g(10, i3);
        }
    }

    public final void p3(int i2) {
        st.z0(111, i2);
        M = i2;
        int iB = this.E.b(15, 0);
        int i3 = M;
        if (iB != i3) {
            this.E.g(15, i3);
        }
    }
}
