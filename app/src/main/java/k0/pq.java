package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import app.App;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class pq extends nt {
    public static int L = 255;
    public static int M = 0;
    public static int N = 0;
    public static int O = 0;
    public static int P = 20;
    public static int Q = 22;
    public static int R;
    public static int S;
    public static int T;
    public static int U;
    public static int V;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9109h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9103b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9104c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9105d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9106e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9107f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9108g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9110i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f9111j = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 18}, new int[]{7, 12}, new int[]{33, 1}, new int[]{34, 54}, new int[]{35, 1}, new int[]{36, 0}, new int[]{37, 7}, new int[]{38, 8}, new int[]{39, 54}, new int[]{40, 18}, new int[]{41, 6}, new int[]{42, 5}, new int[]{43, 31}, new int[]{44, 30}, new int[]{45, 29}, new int[]{46, 34}, new int[]{47, 35}, new int[]{48, 32}, new int[]{49, 33}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f9112k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9113l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f9114m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f9115n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9116o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f9117p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9118q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f9119r = new g();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9120s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9121t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9122u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9123v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9124w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9125x = 8;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9126y = 9;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f9127z = 10;
    public final int A = 11;
    public final int B = 13;
    public final int C = 12;
    public final int D = 25;
    public final int E = 26;
    public final int F = 1;
    public int G = 0;
    public o1.g0 H = new o1.g0(getClass().getSimpleName(), 32);
    public int I = 0;
    public Runnable J = new h();
    public Runnable K = new i();

    public class a implements o1.p {
        public a() {
        }

        @Override // o1.p
        public void d(Object obj) {
            pq pqVar = pq.this;
            int i2 = pqVar.f9120s;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                pqVar.f9120s = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    pqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (pqVar.f9122u) {
                    pqVar.a3(false);
                }
            }
        }
    }

    public class b implements o1.p {
        public b() {
        }

        @Override // o1.p
        public void d(Object obj) {
            pq pqVar = pq.this;
            int i2 = pqVar.f9120s;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                pqVar.f9120s = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    pqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (pqVar.f9122u) {
                    pqVar.a3(false);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17361w;
            if (i2 == 0) {
                st.z0(112, 0);
            } else {
                if (i2 != 1) {
                    return;
                }
                st.z0(112, 1);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17352r0 == 0) {
                pq pqVar = pq.this;
                int i2 = pqVar.f9105d;
                if (i2 >= 0) {
                    pqVar.f9105d = i2 - 1;
                }
                if (pqVar.f9105d == 0) {
                    int i3 = pqVar.f9104c;
                    if (i3 == 1) {
                        if (!pqVar.f9107f && !o1.u.a0()) {
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            pq.this.f9107f = true;
                            o1.u.z();
                            float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            pq.this.f9106e = y0.f.f18032c;
                            y0.h.t0((int) f2);
                        }
                    } else if (i3 == 0) {
                        if (pqVar.f9107f && o1.u.a0()) {
                            y0.h.t0(pq.this.f9106e);
                            a.i.a0(100L);
                            o1.u.k();
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        pq.this.f9107f = false;
                    }
                }
            }
            pq pqVar2 = pq.this;
            int i4 = pqVar2.f9116o;
            if (i4 > 0) {
                int i5 = i4 - 1;
                pqVar2.f9116o = i5;
                if (i5 == 0 && u0.b.D != 13) {
                    y0.h.u0(pq.Q);
                    pq pqVar3 = pq.this;
                    if (pqVar3.f9122u) {
                        pqVar3.a3(false);
                    }
                }
            }
            if (o1.u.S("com.syu.fourcamera2")) {
                pq pqVar4 = pq.this;
                int i6 = pqVar4.f9113l + 1;
                pqVar4.f9113l = i6;
                if (i6 >= 2) {
                    z.k.s(227, 144, 1, 41);
                    pq.this.f9113l = 0;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    pq.this.a3(true);
                } else {
                    pq.this.a3(false);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pq.L;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    int i4 = pq.L;
                    if (i4 == 13 || i4 == 255) {
                        y0.h.u0(pq.Q);
                        z.k.s(227, 198, 2, 176, 3);
                    }
                    pq pqVar = pq.this;
                    if (pqVar.f9122u) {
                        pqVar.a3(false);
                    }
                }
                pq.L = u0.b.D;
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            pq pqVar = pq.this;
            pqVar.f9118q = y0.f.Q0;
            if (u0.b.D == 13) {
                pqVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
            } else if (pqVar.f9122u) {
                pqVar.a3(false);
            }
        }
    }

    public class h implements Runnable {
        public h() {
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
            pq.L = 255;
            l0.b0.b(pq.this.K);
            pq.this.I = 5;
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            pq pqVar = pq.this;
            int i2 = pqVar.I - 1;
            pqVar.I = i2;
            if (i2 <= 0) {
                l0.b0.p0(pqVar.K);
                pq.this.I = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                pq pqVar2 = pq.this;
                pqVar2.w3(pqVar2.H.b(7, 0));
                pq pqVar3 = pq.this;
                pqVar3.u3(pqVar3.H.b(10, 20));
                pq pqVar4 = pq.this;
                pqVar4.o3(pqVar4.H.b(11, 22));
                pq pqVar5 = pq.this;
                pqVar5.v3(pqVar5.H.b(25, 0));
                pq pqVar6 = pq.this;
                pqVar6.q3(pqVar6.H.b(13, 0));
                int i3 = pt.f9191a;
                if (i3 == 5308872 || i3 == 5374408) {
                    pq pqVar7 = pq.this;
                    pqVar7.x3(pqVar7.H.b(26, 0));
                }
                switch (pt.f9191a) {
                    case 1442248:
                    case 6291912:
                    case 10617288:
                    case 10879432:
                        pq pqVar8 = pq.this;
                        pqVar8.p3(pqVar8.H.b(12, 0));
                        pq.this.s3(0);
                        break;
                    case 1507784:
                    case 6357448:
                    case 10682824:
                    case 10944968:
                        pq pqVar9 = pq.this;
                        pqVar9.p3(pqVar9.H.b(12, 0));
                        pq.this.s3(3);
                        break;
                    case 1573320:
                    case 6422984:
                    case 10748360:
                    case 11010504:
                    case 11141576:
                    case 11272648:
                        pq pqVar10 = pq.this;
                        pqVar10.p3(pqVar10.H.b(12, 0));
                        pq.this.s3(1);
                        break;
                    case 1638856:
                    case 6488520:
                    case 10813896:
                    case 11076040:
                    case 11207112:
                    case 11338184:
                        pq.this.p3(0);
                        pq.this.s3(2);
                        break;
                    case 9961928:
                    case 10093000:
                    case 11403720:
                    case 11469256:
                    case 12255688:
                        pq.this.p3(1);
                        pq.this.s3(2);
                        break;
                    case 10027464:
                    case 10158536:
                    case 11534792:
                    case 11600328:
                    case 11665864:
                    case 12321224:
                        pq.this.p3(1);
                        pq.this.s3(2);
                        break;
                    default:
                        pq pqVar11 = pq.this;
                        pqVar11.p3(pqVar11.H.b(12, 0));
                        pq pqVar12 = pq.this;
                        pqVar12.s3(pqVar12.H.b(1, 0));
                        break;
                }
                if (!o1.u.S(a.b.Q) && u0.b.D != 13) {
                    y0.h.u0(pq.Q);
                    z.k.s(227, 198, 2, 181, 0);
                    z.k.s(227, 198, 2, 176, 3);
                }
                switch (pt.f9191a) {
                    case 14287304:
                    case 14352840:
                    case 15729095:
                    case 15860167:
                        z.k.s(227, 198, 2, 3, 0);
                        break;
                    case 14418376:
                    case 14483912:
                    case 15794631:
                    case 15925703:
                        z.k.s(227, 198, 2, 3, 1);
                        break;
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.H.a();
        u0.c.f17381m.a(this.J, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        y0.g.f18105t.a(this.f9119r, 1);
        y0.g.f18096k.a(new a());
        h0.d.f2523a.a(this.f9115n, 1);
        u0.c.f17369a.a(this.f9117p, 1);
        l0.b0.a(this.f9114m);
        u0.c.f17394z.a(this.f9112k, 1);
        switch (pt.f9191a) {
            case 5308872:
            case 5374408:
                if (g.f.n(11) || g.f.n(9)) {
                    if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) != 2) {
                        SystemProperties.set("sys.fyt.cvbs_0.bus_width", "2");
                        st.s0();
                    }
                    break;
                } else if (g.f.n(13) && SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) != 2) {
                    SystemProperties.set("sys.fyt.cvbs_2.bus_width", "2");
                    st.s0();
                    break;
                }
                break;
            case 10027464:
            case 10158536:
            case 11534792:
            case 11600328:
            case 11665864:
            case 12321224:
                if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                    if (g.f.n(11) || g.f.n(9)) {
                        if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) != 4) {
                            SystemProperties.set("sys.fyt.cvbs_0.bus_width", "4");
                            st.s0();
                        }
                        if (!SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                            SystemProperties.set("persist.lesc.customer_platform", "8918L");
                            st.s0();
                        }
                    } else if (g.f.n(13)) {
                        if (SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) != 4) {
                            SystemProperties.set("sys.fyt.cvbs_2.bus_width", "4");
                            st.s0();
                        }
                        if (!SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                            SystemProperties.set("persist.lesc.customer_platform", "8918L");
                            st.s0();
                        }
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        int i4 = 0;
        if (b2 != 32) {
            if (b2 == 39) {
                a.f.p().t(LogType.CANBUS, "persist.lesc.customer_platform  == " + SystemProperties.get("persist.lesc.customer_platform"));
                int i5 = i2 + 2;
                st.z0(10, (bArr[i5] >> 7) & 1);
                st.z0(11, (bArr[i5] >> 6) & 1);
                st.z0(12, (bArr[i5] >> 5) & 1);
                st.z0(13, (bArr[i5] >> 4) & 1);
                st.z0(62, (bArr[i5] >> 2) & 1);
                st.z0(65, (bArr[i5] >> 1) & 1);
                st.z0(16, (bArr[i5] >> 0) & 1);
                int i6 = i2 + 3;
                st.z0(18, (bArr[i6] >> 7) & 1);
                st.z0(19, (bArr[i6] >> 6) & 1);
                st.z0(20, (bArr[i6] >> 5) & 1);
                st.z0(49, (bArr[i6] >> 4) & 1);
                st.z0(21, (bArr[i6] >> 0) & 15);
                int i7 = i2 + 4;
                int i8 = bArr[i7] & 255;
                int i9 = i2 + 5;
                int i10 = bArr[i9] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i8 = bArr[i9] & 255;
                    i10 = bArr[i7] & 255;
                }
                if (i8 == 0) {
                    st.z0(27, -2);
                } else if (i8 != 255) {
                    st.z0(27, i8);
                } else {
                    st.z0(27, -3);
                }
                if (i10 == 0) {
                    st.z0(28, -2);
                } else if (i10 != 255) {
                    st.z0(28, i10);
                } else {
                    st.z0(28, -3);
                }
                int i11 = i2 + 6;
                st.z0(54, (bArr[i11] >> 7) & 1);
                st.z0(52, (bArr[i11] >> 6) & 1);
                st.z0(33, (bArr[i11] >> 5) & 1);
                st.z0(55, (bArr[i11] >> 4) & 1);
                st.z0(37, (bArr[i11] >> 3) & 1);
                st.z0(76, (bArr[i11] >> 1) & 3);
                int i12 = i2 + 7;
                st.z0(29, (bArr[i12] >> 4) & 15);
                st.z0(30, (bArr[i12] >> 0) & 15);
                int i13 = i2 + 8;
                st.z0(46, (bArr[i13] >> 6) & 1);
                st.z0(47, (bArr[i13] >> 5) & 1);
                st.z0(69, (bArr[i13] >> 4) & 1);
                st.z0(44, (bArr[i13] >> 0) & 15);
                int i14 = i2 + 9;
                int i15 = bArr[i14] & 255;
                if (i15 == 0) {
                    st.z0(40, -2);
                } else if (i15 != 255) {
                    st.z0(40, bArr[i14] & 255);
                } else {
                    st.z0(40, -3);
                }
                int i16 = i2 + 10;
                st.z0(42, (bArr[i16] >> 7) & 1);
                st.z0(86, (bArr[i16] >> 6) & 1);
                st.z0(67, (bArr[i16] >> 5) & 1);
                st.z0(43, (bArr[i16] >> 4) & 1);
                st.z0(81, (bArr[i16] >> 3) & 1);
                if (bArr[i2 + 1] >= 10) {
                    int i17 = i2 + 11;
                    st.z0(93, (bArr[i17] >> 6) & 3);
                    st.z0(94, (bArr[i17] >> 4) & 3);
                    return;
                }
                return;
            }
            if (b2 == 41) {
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 7800);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 53) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i18 = i2 + 2;
                    l0.c0.b((bArr[i18] >> 5) & 1, (bArr[i18] >> 4) & 1, 0);
                } else {
                    int i19 = i2 + 2;
                    l0.c0.a((bArr[i19] >> 5) & 1, (bArr[i19] >> 4) & 1, 0);
                }
                st.z0(104, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(105, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
                st.z0(106, bArr[i2 + 12] & 255);
                int i20 = i2 + 13;
                st.z0(107, (bArr[i20] >> 7) & 1);
                st.z0(108, (bArr[i20] >> 6) & 1);
                int i21 = bArr[i2 + 8] & 255;
                if (i21 == 255 || i21 == 0) {
                    u0.d.A3(0);
                    return;
                } else {
                    u0.d.B3((pt.f9203g[37] == 1 || SystemProperties.getInt("persist.fyt.temperature", 0) == 1) ? (((i21 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i21 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    return;
                }
            }
            if (b2 == 57) {
                int i22 = i2 + 2;
                if (this.f9103b != bArr[i22]) {
                    byte b3 = bArr[i22];
                    this.f9103b = b3;
                    if (b3 == 1) {
                        if (o1.u.a0()) {
                            return;
                        }
                        this.f9108g = true;
                        o1.u.z();
                        return;
                    }
                    if (b3 == 0) {
                        if (this.f9108g && o1.u.a0()) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        this.f9108g = false;
                        return;
                    }
                    return;
                }
                return;
            }
            switch (b2) {
                case 34:
                    u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                    break;
                case 35:
                    int i23 = i2 + 2;
                    int i24 = bArr[i23] & 255;
                    int i25 = i2 + 3;
                    int i26 = bArr[i25] & 255;
                    int i27 = i2 + 4;
                    int i28 = bArr[i27] & 255;
                    int i29 = i2 + 5;
                    int i30 = bArr[i29] & 255;
                    if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && this.f9104c == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 5;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i24;
                    l0.c0.f13058h = i26;
                    l0.c0.f13059i = i28;
                    l0.c0.f13060j = i30;
                    u0.d.D2(l0.c0.E0(bArr[i23] & 255));
                    u0.d.E2(l0.c0.E0(bArr[i25] & 255));
                    u0.d.F2(l0.c0.E0(bArr[i27] & 255));
                    u0.d.G2(l0.c0.E0(bArr[i29] & 255));
                    break;
                case 36:
                    byte b4 = bArr[i2 + 2];
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(2, (b4 >> 6) & 1);
                        st.z0(1, (b4 >> 7) & 1);
                    } else {
                        st.z0(2, (b4 >> 7) & 1);
                        st.z0(1, (b4 >> 6) & 1);
                    }
                    st.z0(4, (b4 >> 5) & 1);
                    st.z0(3, (b4 >> 4) & 1);
                    st.z0(5, (b4 >> 3) & 1);
                    st.z0(0, (b4 >> 2) & 1);
                    int i31 = i2 + 3;
                    if (this.f9104c != ((bArr[i31] >> 0) & 1)) {
                        int i32 = (bArr[i31] >> 0) & 1;
                        this.f9104c = i32;
                        if (u0.b.f17352r0 == 0) {
                            if (i32 == 1) {
                                this.f9105d = 5;
                            } else if (i32 == 0) {
                                this.f9105d = 5;
                            }
                        }
                    }
                    break;
            }
        }
        byte b5 = bArr[i2 + 2];
        byte b6 = bArr[i2 + 3];
        this.f9110i = b5 & 255;
        int i33 = 0;
        while (true) {
            iArr = this.f9111j;
            if (i33 >= iArr.length) {
                break;
            }
            int i34 = this.f9110i;
            if (i34 == iArr[i33][0]) {
                if (i34 == 0) {
                    break;
                }
                this.f9109h = i33;
                break;
            }
            i33++;
        }
        int i35 = this.f9110i;
        if (i35 == 1) {
            if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                if (T == 1 && (b6 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                }
                return;
            }
            int i36 = b6 & 255;
            if (i36 == 1) {
                z.k.s(227, 198, 2, 2, 3);
                return;
            } else {
                if (i36 == 0) {
                    z.k.s(227, 198, 2, 2, 0);
                    return;
                }
                return;
            }
        }
        if (i35 == 2) {
            if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                if (T == 1 && (b6 & 255) == 1) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            int i37 = b6 & 255;
            if (i37 == 1) {
                z.k.s(227, 198, 2, 2, 4);
                return;
            } else {
                if (i37 == 0) {
                    z.k.s(227, 198, 2, 2, 0);
                    return;
                }
                return;
            }
        }
        if (i35 == 3) {
            if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                if ((b6 & 255) == 1) {
                    l0.b0.l0(4, 0);
                    l0.b0.l0(4, 1);
                    return;
                }
                return;
            }
            if (!o1.u.a0()) {
                if ((b6 & 255) == 1) {
                    l0.b0.l0(4, 0);
                    l0.b0.l0(4, 1);
                    return;
                }
                return;
            }
            int i38 = b6 & 255;
            if (i38 == 1) {
                z.k.s(227, 198, 2, 2, 9);
                return;
            } else {
                if (i38 == 0) {
                    z.k.s(227, 198, 2, 2, 0);
                    return;
                }
                return;
            }
        }
        if (i35 == 4) {
            if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                if ((b6 & 255) == 1) {
                    l0.b0.l0(3, 0);
                    l0.b0.l0(3, 1);
                    return;
                }
                return;
            }
            if (!o1.u.a0()) {
                if ((b6 & 255) == 1) {
                    l0.b0.l0(3, 0);
                    l0.b0.l0(3, 1);
                    return;
                }
                return;
            }
            int i39 = b6 & 255;
            if (i39 == 1) {
                z.k.s(227, 198, 2, 2, 8);
                return;
            } else {
                if (i39 == 0) {
                    z.k.s(227, 198, 2, 2, 0);
                    return;
                }
                return;
            }
        }
        if (i35 == 6) {
            if ((b6 & 255) == 1) {
                if (pt.f9191a == 5439943) {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                } else if (h0.c.E != 4) {
                    l0.b0.l0(13, 0);
                    l0.b0.l0(13, 1);
                    return;
                } else {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                }
            }
            return;
        }
        if (i35 == 7) {
            if ((b6 & 255) == 1) {
                if (pt.f9191a == 5439943) {
                    l0.b0.l0(26, 0);
                    l0.b0.l0(26, 1);
                    return;
                }
                int i40 = h0.c.E;
                if (i40 == 3 || i40 == 4 || i40 == 5) {
                    l0.b0.l0(26, 0);
                    l0.b0.l0(26, 1);
                    return;
                } else {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                    return;
                }
            }
            return;
        }
        if (i35 == 34) {
            if ((b6 & 255) == 1) {
                o1.u.i();
                return;
            }
            return;
        }
        switch (i35) {
            case 36:
                if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                    int i41 = b6 & 255;
                    if (i41 == 1) {
                        z.k.s(227, 198, 2, 2, 2);
                    } else if (i41 == 0) {
                        z.k.s(227, 198, 2, 2, 0);
                    }
                } else if (this.G != b6) {
                    this.G = b6;
                    if (b6 == 1) {
                        l0.b0.l0(0, 0);
                    } else if (b6 == 0) {
                        l0.b0.l0(0, 1);
                    }
                }
                break;
            case 37:
                if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                    while (i4 < (b6 & 255)) {
                        z.k.s(227, 198, 2, 2, 3);
                        a.i.a0(100L);
                        z.k.s(227, 198, 2, 2, 0);
                        i4++;
                    }
                } else if (T == 1) {
                    for (int i42 = 0; i42 < (b6 & 255); i42++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                }
                break;
            case 38:
                if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                    while (i4 < (b6 & 255)) {
                        z.k.s(227, 198, 2, 2, 4);
                        a.i.a0(100L);
                        z.k.s(227, 198, 2, 2, 0);
                        i4++;
                    }
                } else if (T == 1) {
                    for (int i43 = 0; i43 < (b6 & 255); i43++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                break;
            case 39:
                if ((b6 & 255) == 1) {
                    if (pt.f9191a == 5439943) {
                        o1.u.i();
                    } else {
                        o1.u.c1();
                    }
                }
                break;
            default:
                switch (i35) {
                    case 41:
                        if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                            if (o1.u.a0()) {
                                int i44 = b6 & 255;
                                if (i44 == 1) {
                                    z.k.s(227, 198, 2, 2, 10);
                                } else if (i44 == 0) {
                                    z.k.s(227, 198, 2, 2, 0);
                                }
                            } else if ((b6 & 255) == 1) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        } else if ((b6 & 255) == 1) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        break;
                    case 42:
                        if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                            if (o1.u.a0()) {
                                int i45 = b6 & 255;
                                if (i45 == 1) {
                                    z.k.s(227, 198, 2, 2, 1);
                                } else if (i45 == 0) {
                                    z.k.s(227, 198, 2, 2, 0);
                                }
                            } else if ((b6 & 255) == 1) {
                                l0.b0.l0(5, 0);
                                l0.b0.l0(5, 1);
                            }
                        } else if ((b6 & 255) == 1) {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                        }
                        break;
                    case 43:
                        if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                            for (int i46 = 0; i46 < (b6 & 255); i46++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (o1.u.a0()) {
                            while (i4 < (b6 & 255)) {
                                z.k.s(227, 198, 2, 2, 6);
                                a.i.a0(100L);
                                z.k.s(227, 198, 2, 2, 0);
                                i4++;
                            }
                        } else {
                            for (int i47 = 0; i47 < (b6 & 255); i47++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        }
                        break;
                    case 44:
                        if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) != 4) {
                            for (int i48 = 0; i48 < (b6 & 255); i48++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        } else if (o1.u.a0()) {
                            while (i4 < (b6 & 255)) {
                                z.k.s(227, 198, 2, 2, 5);
                                a.i.a0(100L);
                                z.k.s(227, 198, 2, 2, 0);
                                i4++;
                            }
                        } else {
                            for (int i49 = 0; i49 < (b6 & 255); i49++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        }
                        break;
                    case 45:
                        if (SystemProperties.getInt("persist.fyt.lzgmtype", 0) == 4) {
                            if (o1.u.a0()) {
                                int i50 = b6 & 255;
                                if (i50 == 1) {
                                    z.k.s(227, 198, 2, 2, 7);
                                } else if (i50 == 0) {
                                    z.k.s(227, 198, 2, 2, 0);
                                }
                            } else if ((b6 & 255) == 1) {
                                l0.b0.l0(29, 0);
                                l0.b0.l0(29, 1);
                            }
                        } else if ((b6 & 255) == 1) {
                            l0.b0.l0(29, 0);
                            l0.b0.l0(29, 1);
                        }
                        break;
                    default:
                        int i51 = b6 & 255;
                        if (i51 == 1) {
                            if (i33 < iArr.length) {
                                l0.b0.l0(iArr[i33][1], 0);
                            }
                        } else if (i51 == 0) {
                            int i52 = this.f9109h;
                            if (i52 < iArr.length && i52 != 255) {
                                l0.b0.l0(iArr[i52][1], 1);
                            }
                            this.f9109h = 255;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.H.j();
        u0.c.f17381m.d(this.J);
        l0.b0.p0(this.K);
        y0.g.f18105t.d(this.f9119r);
        h0.d.f2523a.d(this.f9115n);
        u0.c.f17369a.d(this.f9117p);
        l0.b0.o0(this.f9114m);
        u0.c.f17394z.d(this.f9112k);
        y0.g.f18096k.d(new b());
        switch (pt.f9191a) {
            case 5308872:
            case 5374408:
                if (g.f.n(11) || g.f.n(9)) {
                    if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) == 2) {
                        SystemProperties.set("sys.fyt.cvbs_0.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                        st.s0();
                    }
                    break;
                } else if (g.f.n(13) && SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) == 2) {
                    SystemProperties.set("sys.fyt.cvbs_2.bus_width", ProxyProperties.LOCAL_EXCL_LIST);
                    st.s0();
                    break;
                }
                break;
            case 10027464:
            case 10158536:
            case 11534792:
            case 11600328:
            case 11665864:
                if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                    if (g.f.n(11) || g.f.n(9)) {
                        if (SystemProperties.getInt("sys.fyt.cvbs_0.bus_width", 0) == 4) {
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
                break;
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 114) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                if ((iArr[0] & 255) == 254) {
                    w3(iArr[1]);
                } else if ((iArr[0] & 255) == 253) {
                    u3(iArr[1]);
                } else if ((iArr[0] & 255) == 252) {
                    o3(iArr[1]);
                } else if ((iArr[0] & 255) == 250) {
                    q3(iArr[1]);
                } else if ((iArr[0] & 255) == 247) {
                    v3(iArr[1]);
                } else if ((iArr[0] & 255) == 246) {
                    p3(iArr[1]);
                } else if ((iArr[0] & 255) == 245) {
                    x3(iArr[1]);
                } else if ((iArr[0] & 255) != 0) {
                    z.k.s(227, 198, 2, iArr[0], iArr[1]);
                } else {
                    z.k.s(227, 198, 2, 0, iArr[1]);
                    s3(iArr[1]);
                }
                break;
            case 1:
                z.k.s(227, 200, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                break;
            case 2:
                if (iArr[0] == 0) {
                    if (!SystemProperties.getBoolean("persist.lesc.video.ignore", false)) {
                        y0.h.u0(P);
                    }
                    int i3 = h0.c.E;
                    if ((i3 == 3 || i3 == 4 || i3 == 5) && !this.f9122u) {
                        a3(true);
                    }
                } else {
                    this.f9116o = 15;
                }
                z.k.s(227, 192, 1, iArr[0]);
                break;
            case 3:
                z.k.s(227, 193, 1, iArr[0]);
                break;
            case 4:
                z.k.s(227, 194, 1, iArr[0]);
                break;
            case 5:
                t3(iArr[0]);
                r3(iArr[1]);
                break;
            case 6:
                if (pt.U == 1) {
                    o1.x.x(pt.f9201f, 1001, iArr[0]);
                }
                break;
            case 7:
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                break;
        }
    }

    public final void a3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.f9122u);
        if (this.f9122u == z2) {
            return;
        }
        this.f9122u = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f9122u);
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

    public final void o3(int i2) {
        st.z0(99, i2);
        Q = i2;
        int iB = this.H.b(11, 22);
        int i3 = Q;
        if (iB != i3) {
            this.H.g(11, i3);
        }
    }

    public final void p3(int i2) {
        st.z0(111, i2);
        z.k.s(227, 198, 2, 3, i2);
        S = i2;
        int iB = this.H.b(12, 0);
        int i3 = S;
        if (iB != i3) {
            this.H.g(12, i3);
        }
    }

    public final void q3(int i2) {
        st.z0(110, i2);
        R = i2;
        int iB = this.H.b(13, 0);
        int i3 = R;
        if (iB != i3) {
            this.H.g(13, i3);
        }
    }

    public final void r3(int i2) {
        st.z0(103, 65535 & i2);
        O = i2;
        if (this.H.b(9, 0) != O) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(O)));
            this.H.g(9, O);
        }
    }

    public final void s3(int i2) {
        st.z0(109, i2);
        V = i2;
        int iB = this.H.b(1, 0);
        int i3 = V;
        if (iB != i3) {
            this.H.g(1, i3);
        }
    }

    public final void t3(int i2) {
        st.z0(102, 65535 & i2);
        N = i2;
        if (this.H.b(8, 0) != N) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(N)));
            this.H.g(8, N);
        }
    }

    public final void u3(int i2) {
        st.z0(98, i2);
        P = i2;
        int iB = this.H.b(10, 20);
        int i3 = P;
        if (iB != i3) {
            this.H.g(10, i3);
        }
    }

    public final void v3(int i2) {
        st.z0(100, i2);
        T = i2;
        int iB = this.H.b(25, 0);
        int i3 = T;
        if (iB != i3) {
            this.H.g(25, i3);
        }
    }

    public final void w3(int i2) {
        st.z0(101, i2);
        M = i2;
        f1.q qVarE = f1.o.g().e(15);
        if (qVarE != null && (qVarE instanceof f1.l)) {
            int i3 = M;
            if (i3 == 0) {
                ((f1.l) qVarE).d0(-1);
            } else if (i3 == 1) {
                ((f1.l) qVarE).d0(222);
            } else if (i3 == 2) {
                ((f1.l) qVarE).d0(218);
            } else if (i3 == 3) {
                ((f1.l) qVarE).d0(219);
            }
        }
        int iB = this.H.b(7, 0);
        int i4 = M;
        if (iB != i4) {
            this.H.g(7, i4);
        }
    }

    public final void x3(int i2) {
        st.z0(113, i2);
        U = i2;
        if (this.H.b(26, 0) != U) {
            SystemProperties.set("persist.sys.screenrotate180", String.format(Locale.US, "%d", Integer.valueOf(U)));
            this.H.g(26, U);
        }
    }
}
