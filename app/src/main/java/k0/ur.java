package k0;

import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ur extends nt implements o1.q {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static int f11155a0 = 255;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static int f11156b0 = 20;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static int f11157c0 = 36;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static int f11158d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static int f11159e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static int f11160f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static int f11161g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static int f11162h0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11169h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11163b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11164c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11165d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11166e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11167f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11168g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11170i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f11171j = {new int[]{1, 34}, new int[]{2, 35}, new int[]{3, 32}, new int[]{4, 33}, new int[]{5, 82}, new int[]{6, 81}, new int[]{7, 80}, new int[]{8, 5}, new int[]{9, 54}, new int[]{10, -1}, new int[]{11, 18}, new int[]{12, 6}, new int[]{13, 55}, new int[]{14, 1}, new int[]{15, 38}, new int[]{16, 2}, new int[]{17, 18}, new int[]{18, 26}, new int[]{19, 50}, new int[]{20, 13}, new int[]{23, 3}, new int[]{24, 4}, new int[]{25, 16}, new int[]{26, 0}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f11172k = new byte[1024];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11173l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11174m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11175n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11176o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f11177p = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f11178q = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11179r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11180s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11181t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11182u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11183v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f11184w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11185x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f11186y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f11187z = 0;
    public int A = 0;
    public Runnable B = new d();
    public Runnable C = new e();
    public Runnable D = new h();
    public Runnable E = new i();
    public int F = 0;
    public Runnable G = new j();
    public Runnable H = new k();
    public int I = 0;
    public Runnable J = new l();
    public int K = 0;
    public Runnable L = new a();
    public int M = 0;
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public final int Q = 10;
    public final int R = 11;
    public final int S = 15;
    public final int T = 23;
    public final int U = 24;
    public final int V = 25;
    public o1.g0 W = new o1.g0(getClass().getSimpleName(), 32);
    public int X = 10;
    public Runnable Y = new b();
    public Runnable Z = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ur.this.K = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0);
            if (u0.b.D == 13) {
                ur.this.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            ur urVar = ur.this;
            if (urVar.O) {
                urVar.c3(false);
            }
        }
    }

    public class b implements Runnable {
        public b() {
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
            l0.b0.b(ur.this.Z);
            ur.this.X = 10;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ur urVar = ur.this;
            int i2 = urVar.X - 1;
            urVar.X = i2;
            if (i2 <= 0 || i2 >= 10) {
                l0.b0.p0(urVar.Z);
                ur.this.X = 11;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                ur.y3(new byte[]{46, -127, 1, 1, 0});
                z.k.s(227, 144, 2, 48, 0);
                z.k.s(227, 144, 2, 56, 0);
                ur urVar2 = ur.this;
                urVar2.w3(urVar2.W.b(10, 20));
                ur urVar3 = ur.this;
                urVar3.s3(urVar3.W.b(11, 36));
                ur urVar4 = ur.this;
                urVar4.x3(urVar4.W.b(15, 0));
                ur urVar5 = ur.this;
                urVar5.t3(urVar5.W.b(23, 0));
                ur urVar6 = ur.this;
                urVar6.u3(urVar6.W.b(24, 0));
                ur urVar7 = ur.this;
                urVar7.v3(urVar7.W.b(25, 0));
                if (!o1.u.S(a.b.Q) && u0.b.D != 13) {
                    y0.h.u0(ur.f11157c0);
                    z.k.s(227, 192, 2, 1, 0);
                } else if (o1.u.S(a.b.Q)) {
                    l0.b0.l0(5, 0);
                    l0.b0.l0(5, 1);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ur urVar = ur.this;
            urVar.A++;
            if (urVar.X == 11) {
                urVar.b3();
                ur urVar2 = ur.this;
                if (urVar2.A > 2) {
                    urVar2.A = 0;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            if (y0.f.f18050i == 1 || (i2 = y0.f.C0) == 0) {
                ur.this.f11185x = 255;
            } else {
                ur.this.f11185x = i2;
            }
            ur.this.b3();
        }
    }

    public class f implements o1.p {
        public f() {
        }

        @Override // o1.p
        public void d(Object obj) {
            ur urVar = ur.this;
            int i2 = urVar.M;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                urVar.M = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    urVar.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (urVar.O) {
                    urVar.c3(false);
                }
            }
        }
    }

    public class g implements o1.p {
        public g() {
        }

        @Override // o1.p
        public void d(Object obj) {
            ur urVar = ur.this;
            int i2 = urVar.M;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                urVar.M = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    urVar.c3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (urVar.O) {
                    urVar.c3(false);
                }
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17352r0 == 0) {
                a.f.p().t(LogType.CANBUS, "mCarBackDelayTime  = " + ur.f11161g0 + "----DataMain.sAppId = " + u0.b.D);
                if (ur.f11160f0 == 1) {
                    if (ur.f11161g0 > 0) {
                        ur.j3();
                    }
                    if (ur.f11161g0 <= 0) {
                        ur urVar = ur.this;
                        if (urVar.f11163b == 0 && urVar.f11164c == 0) {
                            a.i.a0(100L);
                            if (ur.this.f11166e && o1.u.a0()) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                                y0.h.t0(ur.this.f11168g);
                            }
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                            ur.this.f11166e = false;
                        }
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

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ur urVar = ur.this;
            int i2 = urVar.I;
            if (i2 > 0) {
                int i3 = i2 - 1;
                urVar.I = i3;
                if (i3 == 0 && u0.b.D != 13) {
                    y0.h.u0(ur.f11157c0);
                    ur urVar2 = ur.this;
                    if (urVar2.O) {
                        urVar2.c3(false);
                    }
                }
            }
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                ur urVar3 = ur.this;
                int i4 = urVar3.F + 1;
                urVar3.F = i4;
                if (i4 >= 2) {
                    z.k.s(227, 144, 2, 41, 0);
                    ur.this.F = 0;
                }
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    ur.this.c3(true);
                } else {
                    ur.this.c3(false);
                }
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = ur.f11155a0;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    n1.b bVarP = a.f.p();
                    LogType logType = LogType.CANBUS;
                    bVarP.t(logType, "DataMain.sAppId 22222222222222 = " + u0.b.D);
                    a.f.p().t(logType, "appId_prev 3333333333333 = " + ur.f11155a0);
                    if (ur.f11155a0 == 13) {
                        y0.h.u0(ur.f11157c0);
                    }
                    ur urVar = ur.this;
                    if (urVar.O) {
                        urVar.c3(false);
                    }
                }
                ur.f11155a0 = u0.b.D;
            }
        }
    }

    public static /* synthetic */ int j3() {
        int i2 = f11161g0;
        f11161g0 = i2 - 1;
        return i2;
    }

    public static void y3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (b2 ^ 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.W.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        if (pt.f9191a != 7406023) {
            u0.c.f17381m.a(this.Y, 1);
            y0.g.f18105t.a(this.L, 1);
            y0.g.f18096k.a(new f());
            h0.d.f2523a.a(this.H, 1);
            u0.c.f17369a.a(this.J, 1);
            l0.b0.a(this.G);
            u0.c.f17394z.a(this.E, 1);
            l0.b0.b(this.D);
            l0.b0.b(this.B);
            y0.g.f18089d.a(this.C, 1);
            y0.g.f18090e.a(this.C, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 6) {
            int i4 = bArr[i2 + 2] & 255;
            if (i4 == 2) {
                for (int i5 = 0; i5 < (bArr[i2 + 3] & 255); i5++) {
                    switch (bArr[i2 + 4] & 255) {
                        case 2:
                            a3(48);
                            continue;
                            break;
                        case 3:
                            a3(51);
                            continue;
                            break;
                        case 4:
                            a3(28);
                            continue;
                            break;
                        case 5:
                            a3(18);
                            break;
                        case 6:
                            a3(20);
                            break;
                        case 7:
                            l0.b0.l0(8, 0);
                            l0.b0.l0(8, 1);
                            break;
                    }
                }
                return;
            }
            if (i4 != 3) {
                if (i4 == 17 && (bArr[i2 + 3] & 255) == 1 && (bArr[i2 + 4] & 255) == 7) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                    return;
                }
                return;
            }
            for (int i6 = 0; i6 < (bArr[i2 + 3] & 255); i6++) {
                switch (bArr[i2 + 4] & 255) {
                    case 2:
                        a3(49);
                        break;
                    case 3:
                        a3(52);
                        break;
                    case 4:
                        a3(29);
                        break;
                    case 5:
                        a3(19);
                        break;
                    case 6:
                        a3(21);
                        break;
                    case 7:
                        l0.b0.l0(7, 0);
                        l0.b0.l0(7, 1);
                        break;
                }
            }
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11170i = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f11171j;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f11170i;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f11169h = i7;
                    break;
                }
                i7++;
            }
            int i9 = this.f11170i;
            if (i9 == 8) {
                if (this.f11176o != b4) {
                    if (o1.u.S(a.b.Q)) {
                        if (b4 == 2 && this.f11176o == 1 && this.f11163b == 0 && this.f11164c == 0) {
                            l0.b0.l0(5, 0);
                            l0.b0.l0(5, 1);
                        }
                    } else if (b4 == 2 && this.f11176o == 1) {
                        o1.u.z();
                    } else if (b4 == 0 && this.f11176o == 1) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                    }
                    this.f11176o = b4;
                    return;
                }
                return;
            }
            if (i9 == 10) {
                if ((b4 & 255) != 1 || o1.u.S(a.b.Q)) {
                    return;
                }
                o1.u.z();
                return;
            }
            if (i9 == 26) {
                if (f11158d0 == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                    return;
                }
                return;
            }
            if (i9 == 21) {
                if (f11158d0 == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i9 == 22) {
                if (f11158d0 == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            switch (i9) {
                case 12:
                    if (this.f11176o != b4) {
                        if (o1.u.S(a.b.Q)) {
                            if (b4 == 2 && this.f11176o == 1 && this.f11163b == 0 && this.f11164c == 0) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        } else if (b4 == 2 && this.f11176o == 1) {
                            o1.u.z();
                        } else if (b4 == 0 && this.f11176o == 1) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        this.f11176o = b4;
                    }
                    break;
                case 13:
                    if ((b4 & 255) == 1 && !o1.u.S(a.b.Q)) {
                        l0.b0.l0(55, 0);
                        l0.b0.l0(55, 1);
                        break;
                    }
                    break;
                case 14:
                    if ((b4 & 255) == 1 && !o1.u.S(a.b.Q)) {
                        l0.b0.l0(1, 0);
                        l0.b0.l0(1, 1);
                        break;
                    }
                    break;
                case 15:
                    if ((b4 & 255) == 1 && !o1.u.S(a.b.Q)) {
                        l0.b0.l0(38, 0);
                        l0.b0.l0(38, 1);
                        break;
                    }
                    break;
                case 16:
                    if (this.f11176o != b4) {
                        if (o1.u.S(a.b.Q)) {
                            if (b4 == 2 && this.f11176o == 1 && this.f11163b == 0 && this.f11164c == 0) {
                                l0.b0.l0(5, 0);
                                l0.b0.l0(5, 1);
                            }
                        } else if (b4 == 2 && this.f11176o == 1) {
                            o1.u.z();
                        }
                        this.f11176o = b4;
                    }
                    break;
                default:
                    int i10 = b4 & 255;
                    if (i10 == 1) {
                        if (i7 < iArr.length) {
                            l0.b0.l0(iArr[i7][1], 0);
                        }
                    } else if (i10 == 0) {
                        int i11 = this.f11169h;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f11169h = 255;
                    }
                    break;
            }
        }
        if (b2 == 39) {
            int i12 = i2 + 2;
            st.z0(10, (bArr[i12] >> 7) & 1);
            st.z0(11, (bArr[i12] >> 6) & 1);
            st.z0(12, (bArr[i12] >> 5) & 1);
            st.z0(13, (bArr[i12] >> 4) & 1);
            st.z0(65, (bArr[i12] >> 3) & 1);
            st.z0(15, (bArr[i12] >> 2) & 1);
            st.z0(16, (bArr[i12] >> 1) & 1);
            st.z0(62, (bArr[i12] >> 0) & 1);
            int i13 = i2 + 3;
            st.z0(18, (bArr[i13] >> 7) & 1);
            st.z0(19, (bArr[i13] >> 6) & 1);
            st.z0(20, (bArr[i13] >> 5) & 1);
            st.z0(49, (bArr[i13] >> 4) & 1);
            st.z0(22, (bArr[i13] >> 3) & 1);
            st.z0(23, (bArr[i13] >> 2) & 1);
            st.z0(24, (bArr[i13] >> 1) & 1);
            st.z0(50, (bArr[i13] >> 0) & 1);
            int i14 = i2 + 4;
            int i15 = bArr[i14] & 255;
            int i16 = i2 + 5;
            int i17 = bArr[i16] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i15 = bArr[i16] & 255;
                i17 = bArr[i14] & 255;
            }
            if (i15 == 0) {
                st.z0(27, -2);
            } else if (i15 == 255) {
                st.z0(27, -3);
            } else if (i15 < 30 || i15 > 64) {
                st.z0(27, -1);
            } else {
                st.z0(27, i15 * 5);
            }
            if (i17 == 0) {
                st.z0(28, -2);
            } else if (i17 == 255) {
                st.z0(28, -3);
            } else if (i17 < 30 || i17 > 64) {
                st.z0(28, -1);
            } else {
                st.z0(28, i17 * 5);
            }
            this.f11183v = i15;
            this.f11184w = i17;
            int i18 = i2 + 6;
            this.f11182u = bArr[i18] & 255;
            st.z0(21, bArr[i18] & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(33, (bArr[i18] >> 4) & 1);
            st.z0(56, (bArr[i18] >> 5) & 1);
            int i19 = i2 + 7;
            st.z0(29, (bArr[i19] >> 5) & 7);
            st.z0(30, (bArr[i19] >> 2) & 7);
            st.z0(37, (bArr[i19] >> 0) & 1);
            int i20 = bArr[i2 + 8] & 255;
            int i21 = bArr[i2 + 9] & 255;
            if (i20 == 0) {
                st.z0(40, -2);
            } else if (i20 == 255) {
                st.z0(40, -3);
            } else if (i20 < 30 || i20 > 64) {
                st.z0(40, -1);
            } else {
                st.z0(40, i20 * 5);
            }
            if (i21 == 0) {
                st.z0(41, -2);
            } else if (i21 == 255) {
                st.z0(41, -3);
            } else if (i21 < 30 || i21 > 64) {
                st.z0(41, -1);
            } else {
                st.z0(41, i21 * 5);
            }
            this.f11181t = i20;
            int i22 = i2 + 10;
            st.z0(43, (bArr[i22] >> 4) & 1);
            st.z0(44, bArr[i22] & DhcpPacket.DHCP_DOMAIN_NAME);
            this.f11180s = bArr[i22] & DhcpPacket.DHCP_DOMAIN_NAME;
            int i23 = i2 + 11;
            st.z0(46, (bArr[i23] >> 4) & 1);
            st.z0(47, (bArr[i23] >> 5) & 1);
            st.z0(82, (bArr[i23] >> 2) & 1);
            st.z0(83, (bArr[i23] >> 1) & 1);
            b3();
            return;
        }
        if (b2 == 41) {
            st.j(bArr[i2 + 3], 0, (bArr[i2 + 2] & 1) == 1 ? 0 : 1, 50);
            return;
        }
        if (b2 == 48) {
            this.f11177p = new String(bArr, i2 + 2, i3 - 2);
            st.M(this.f11177p + "--" + this.f11178q);
            return;
        }
        if (b2 == 53) {
            int i24 = i2 + 2;
            st.z0(98, (bArr[i24] >> 2) & 1);
            st.z0(99, (bArr[i24] >> 3) & 1);
            st.z0(100, (bArr[i24] >> 4) & 1);
            this.f11186y = (bArr[i24] >> 4) & 1;
            st.z0(101, (bArr[i24] >> 5) & 1);
            this.f11187z = (bArr[i24] >> 5) & 1;
            l0.c0.N1((bArr[i24] >> 5) & 1, (bArr[i24] >> 5) & 1, 0);
            st.z0(105, bArr[i2 + 3] & 255);
            st.z0(107, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(106, (bArr[i2 + 14] & 255) | ((bArr[i2 + 13] << 8) & 65280));
            return;
        }
        if (b2 == 56) {
            st.z0(112, bArr[i2 + 3] & 255);
            return;
        }
        if (b2 == 127) {
            this.f11178q = new String(bArr, i2 + 2, i3 - 2);
            st.M(this.f11177p + "--" + this.f11178q);
            this.X = 11;
            b3();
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
                int i25 = i2 + 2;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 3;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 4;
                int i30 = bArr[i29] & 255;
                int i31 = i2 + 5;
                int i32 = bArr[i31] & 255;
                if (i26 == 0 && i28 == 0 && i30 == 0 && i32 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i26 || l0.c0.f13058h != i28 || l0.c0.f13059i != i30 || l0.c0.f13060j != i32) && this.f11165d == 1 && this.f11163b == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 8;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i26;
                l0.c0.f13058h = i28;
                l0.c0.f13059i = i30;
                l0.c0.f13060j = i32;
                u0.d.D2(l0.c0.b1(bArr[i25] & 255));
                u0.d.E2(l0.c0.E0(bArr[i27] & 255));
                u0.d.F2(l0.c0.E0(bArr[i29] & 255));
                u0.d.G2(l0.c0.b1(bArr[i31] & 255));
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b5 >> 6) & 1);
                    st.z0(1, (b5 >> 7) & 1);
                } else {
                    st.z0(2, (b5 >> 7) & 1);
                    st.z0(1, (b5 >> 6) & 1);
                }
                st.z0(4, (b5 >> 5) & 1);
                st.z0(3, (b5 >> 4) & 1);
                st.z0(5, (b5 >> 3) & 1);
                st.z0(0, (b5 >> 2) & 1);
                int i33 = i2 + 3;
                st.z0(102, (bArr[i33] >> 5) & 1);
                st.z0(104, (bArr[i33] >> 3) & 1);
                if (this.f11163b != ((bArr[i33] >> 2) & 1) || this.f11164c != ((bArr[i33] >> 6) & 1)) {
                    int i34 = (bArr[i33] >> 2) & 1;
                    this.f11163b = i34;
                    int i35 = (bArr[i33] >> 6) & 1;
                    this.f11164c = i35;
                    if (u0.b.f17352r0 == 0) {
                        if (i34 == 1 || i35 == 1) {
                            if (i34 == 1) {
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(50L);
                            }
                            if (!this.f11166e && !o1.u.a0()) {
                                this.f11166e = true;
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f11168g = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i34 == 0 && i35 == 0) {
                            if (f11160f0 == 0) {
                                a.i.a0(100L);
                                if (this.f11166e && o1.u.a0()) {
                                    l0.b0.l0(6, 0);
                                    l0.b0.l0(6, 1);
                                    y0.h.t0(this.f11168g);
                                }
                                a.i.a0(50L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                this.f11166e = false;
                            } else {
                                f11161g0 = 10;
                            }
                        }
                    }
                }
                if (this.f11165d != ((bArr[i33] >> 7) & 1)) {
                    int i36 = (bArr[i33] >> 7) & 1;
                    this.f11165d = i36;
                    if (i36 == 1 && this.f11163b == 0 && this.X == 11) {
                        if (f11162h0 != 1) {
                            u0.d.C2(1);
                        } else if (!o1.u.a0()) {
                            this.f11167f = true;
                            o1.u.z();
                        }
                    } else if (f11162h0 == 1) {
                        if (this.f11167f && o1.u.a0()) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        this.f11167f = false;
                    } else {
                        u0.d.C2(0);
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.W.j();
        l0.b0.p0(this.D);
        l0.b0.p0(this.B);
        u0.c.f17381m.d(this.Y);
        l0.b0.p0(this.Z);
        y0.g.f18105t.d(this.L);
        h0.d.f2523a.d(this.H);
        u0.c.f17369a.d(this.J);
        l0.b0.o0(this.G);
        u0.c.f17394z.d(this.E);
        y0.g.f18089d.d(this.C);
        y0.g.f18090e.d(this.C);
        y0.g.f18096k.d(new g());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 116) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if ((iArr[0] & 255) == 253) {
                w3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 252) {
                s3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 247) {
                x3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 244) {
                t3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 243) {
                u3(iArr[1]);
                return;
            } else if ((iArr[0] & 255) == 242) {
                v3(iArr[1]);
                return;
            } else {
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 1) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                z.k.s(227, 200, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            }
            if (i2 == 4) {
                z.k.s(227, 203, 2, iArr[0], iArr[1]);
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
                y0.h.u0(f11156b0);
            }
            int i3 = h0.c.E;
            if ((i3 == 3 || i3 == 4 || i3 == 5) && !this.O) {
                c3(true);
            }
        } else {
            this.I = 15;
        }
        if (iArr[0] != 1 || (l0.c0.f13070t == 0 && l0.c0.f13068r == 0 && l0.c0.f13072v == 0 && !l0.c0.f13067q)) {
            z.k.s(227, 192, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, -53, 2, i2, 1);
        a.i.a0(200L);
        z.k.s(227, -53, 2, i2, 0);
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
            a.i.a0(100L);
            return;
        }
        if (this.f11173l + bArr.length > 1024) {
            this.f11173l = 0;
            this.f11174m = 0;
            this.f11175n = 0;
        }
        System.arraycopy(bArr, 0, this.f11172k, this.f11173l, bArr.length);
        int length2 = this.f11173l + bArr.length;
        this.f11173l = length2;
        int i6 = this.f11175n;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f11172k[1];
            int i7 = 2;
            while (true) {
                i4 = this.f11175n;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f11172k[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f11172k;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, i4 - 1);
                z.a.f18154i.i(new byte[]{-1});
                this.f11174m = this.f11175n + 1;
            } else {
                this.f11174m = 1;
            }
            this.f11175n = 0;
        }
        int i8 = this.f11173l - 2;
        while (true) {
            i2 = this.f11174m;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f11172k;
            if (bArr3[i2] == 46) {
                int i9 = bArr3[i2 + 2] & 255;
                this.f11175n = i9;
                int i10 = i9 + i2 + 3;
                this.f11175n = i10;
                if (i10 >= this.f11173l) {
                    this.f11175n = i10 - i2;
                    break;
                }
                byte b4 = bArr3[i2 + 1];
                int i11 = i2 + 2;
                while (true) {
                    i3 = this.f11175n;
                    if (i11 >= i3) {
                        break;
                    }
                    b4 = (byte) (b4 + this.f11172k[i11]);
                    i11++;
                }
                byte b5 = (byte) (b4 ^ 255);
                byte[] bArr4 = this.f11172k;
                if (b5 == bArr4[i3]) {
                    int i12 = this.f11174m;
                    U2(bArr4, i12 + 1, (i3 - i12) - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f11174m = this.f11175n;
                } else {
                    this.f11174m++;
                }
                this.f11175n = 0;
            }
            this.f11174m++;
        }
        if (i2 != 0) {
            int i13 = this.f11173l - i2;
            this.f11173l = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f11172k;
                System.arraycopy(bArr5, i2, bArr5, 0, i13);
            }
            this.f11174m = 0;
        }
    }

    public final void b3() {
        if (pt.f9191a != 7406023) {
            int i2 = this.f11186y;
            if (i2 == 1 && this.f11187z == 0) {
                byte[] bArr = new byte[12];
                bArr[0] = 46;
                bArr[1] = -124;
                bArr[2] = 8;
                bArr[3] = (byte) (this.A % 2 != 0 ? 0 : 1);
                bArr[4] = (byte) this.f11179r;
                bArr[5] = (byte) this.f11180s;
                bArr[6] = (byte) this.f11181t;
                bArr[7] = (byte) this.f11182u;
                bArr[8] = (byte) this.f11183v;
                bArr[9] = (byte) this.f11184w;
                bArr[10] = (byte) this.f11185x;
                bArr[11] = 0;
                y3(bArr);
                return;
            }
            if (i2 == 0 && this.f11187z == 1) {
                byte[] bArr2 = new byte[12];
                bArr2[0] = 46;
                bArr2[1] = -124;
                bArr2[2] = 8;
                bArr2[3] = (byte) (this.A % 2 != 0 ? 0 : 2);
                bArr2[4] = (byte) this.f11179r;
                bArr2[5] = (byte) this.f11180s;
                bArr2[6] = (byte) this.f11181t;
                bArr2[7] = (byte) this.f11182u;
                bArr2[8] = (byte) this.f11183v;
                bArr2[9] = (byte) this.f11184w;
                bArr2[10] = (byte) this.f11185x;
                bArr2[11] = 0;
                y3(bArr2);
                return;
            }
            if (i2 != 1 || this.f11187z != 1) {
                y3(new byte[]{46, -124, 8, 0, (byte) this.f11179r, (byte) this.f11180s, (byte) this.f11181t, (byte) this.f11182u, (byte) this.f11183v, (byte) this.f11184w, (byte) this.f11185x, 0});
                return;
            }
            byte[] bArr3 = new byte[12];
            bArr3[0] = 46;
            bArr3[1] = -124;
            bArr3[2] = 8;
            bArr3[3] = (byte) (this.A % 2 == 0 ? 3 : 0);
            bArr3[4] = (byte) this.f11179r;
            bArr3[5] = (byte) this.f11180s;
            bArr3[6] = (byte) this.f11181t;
            bArr3[7] = (byte) this.f11182u;
            bArr3[8] = (byte) this.f11183v;
            bArr3[9] = (byte) this.f11184w;
            bArr3[10] = (byte) this.f11185x;
            bArr3[11] = 0;
            y3(bArr3);
        }
    }

    public final void c3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.O);
        if (this.O == z2) {
            return;
        }
        this.O = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.O);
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

    public final void s3(int i2) {
        st.z0(110, i2);
        f11157c0 = i2;
        int iB = this.W.b(11, 36);
        int i3 = f11157c0;
        if (iB != i3) {
            this.W.g(11, i3);
        }
    }

    public final void t3(int i2) {
        st.z0(113, i2);
        f11159e0 = i2;
        if (this.W.b(23, 0) != f11159e0) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(f11159e0)));
            this.W.g(23, f11159e0);
        }
    }

    public final void u3(int i2) {
        st.z0(115, i2);
        f11160f0 = i2;
        int iB = this.W.b(24, 0);
        int i3 = f11160f0;
        if (iB != i3) {
            this.W.g(24, i3);
        }
    }

    public final void v3(int i2) {
        st.z0(114, i2);
        f11162h0 = i2;
        int iB = this.W.b(25, 0);
        int i3 = f11162h0;
        if (iB != i3) {
            this.W.g(25, i3);
        }
    }

    public final void w3(int i2) {
        st.z0(109, i2);
        f11156b0 = i2;
        int iB = this.W.b(10, 20);
        int i3 = f11156b0;
        if (iB != i3) {
            this.W.g(10, i3);
        }
    }

    public final void x3(int i2) {
        st.z0(111, i2);
        f11158d0 = i2;
        int iB = this.W.b(15, 0);
        int i3 = f11158d0;
        if (iB != i3) {
            this.W.g(15, i3);
        }
    }
}
