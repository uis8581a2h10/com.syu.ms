package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import app.App;
import com.syu.jni.ToolsJni;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ro extends nt {
    public static int T = 255;
    public static int U = 0;
    public static int V = 0;
    public static int W = 0;
    public static int X = 0;
    public static int Y = 0;
    public static int Z = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static int f9924a0 = 20;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static int f9925b0 = 36;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static int f9926c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static int f9927d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static int f9928e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static int f9929f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static int f9930g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static int f9931h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static int f9932i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static int f9933j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static int f9934k0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9936c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9937d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{12, 5}, new int[]{19, 31}, new int[]{20, 30}, new int[]{23, 54}, new int[]{24, 0}, new int[]{25, 13}, new int[]{32, -1}, new int[]{80, 6}, new int[]{81, 29}, new int[]{82, 2}, new int[]{83, 54}, new int[]{84, 55}, new int[]{85, 1}, new int[]{86, 16}, new int[]{87, 28}, new int[]{87, 27}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9938e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9939f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9940g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9941h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9942i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f9943j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9944k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f9945l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f9946m = new f();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9947n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f9948o = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9949p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f9950q = new h();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9951r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9952s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9953t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9954u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9955v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9956w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9957x = 6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9958y = 7;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f9959z = 8;
    public final int A = 9;
    public final int B = 10;
    public final int C = 11;
    public final int D = 12;
    public final int E = 13;
    public final int F = 14;
    public final int G = 15;
    public final int H = 16;
    public final int I = 17;
    public final int J = 18;
    public final int K = 19;
    public final int L = 20;
    public o1.g0 M = new o1.g0(getClass().getSimpleName(), 32);
    public int N = 0;
    public Runnable O = new i();
    public Runnable P = new j();
    public int Q = -1;
    public int R = -1;
    public Runnable S = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ro roVar = ro.this;
            int i2 = roVar.Q + 1;
            roVar.Q = i2;
            if (i2 < 15 || i2 % 2 != 0) {
                return;
            }
            int i3 = roVar.R;
            if (i3 == 0) {
                z.k.s(227, 248, 2, 0, 2);
            } else if (i3 == 1) {
                z.k.s(227, 248, 2, 1, 2);
            }
        }
    }

    public class b implements o1.p {
        public b() {
        }

        @Override // o1.p
        public void d(Object obj) {
            ro roVar = ro.this;
            int i2 = roVar.f9951r;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                roVar.f9951r = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    roVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (roVar.f9953t) {
                    roVar.a3(false);
                }
            }
        }
    }

    public class c implements o1.p {
        public c() {
        }

        @Override // o1.p
        public void d(Object obj) {
            ro roVar = ro.this;
            int i2 = roVar.f9951r;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                roVar.f9951r = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    roVar.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (roVar.f9953t) {
                    roVar.a3(false);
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
            ro roVar = ro.this;
            int i2 = roVar.f9947n;
            if (i2 > 0) {
                int i3 = i2 - 1;
                roVar.f9947n = i3;
                if (i3 == 0 && u0.b.D != 13 && roVar.f9953t) {
                    roVar.a3(false);
                }
            }
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                ro roVar2 = ro.this;
                int i4 = roVar2.f9944k + 1;
                roVar2.f9944k = i4;
                if (i4 >= 2) {
                    z.k.s(227, 144, 2, 41, 0);
                    ro.this.f9944k = 0;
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
                    ro.this.a3(true);
                } else {
                    ro.this.a3(false);
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = ro.T;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    if (ro.T == 13) {
                        y0.h.u0(ro.f9925b0);
                    }
                    ro roVar = ro.this;
                    if (roVar.f9953t) {
                        roVar.a3(false);
                    }
                }
                ro.T = u0.b.D;
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ro.this.f9949p = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0 + "---- caruitype =   " + ro.this.f9942i);
            if (u0.b.D == 13) {
                ro.this.a3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            ro roVar = ro.this;
            if (roVar.f9953t) {
                roVar.a3(false);
            }
        }
    }

    public class i implements Runnable {
        public i() {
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
            l0.b0.b(ro.this.P);
            ro.this.N = 5;
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ro roVar = ro.this;
            int i2 = roVar.N - 1;
            roVar.N = i2;
            if (i2 <= 0) {
                l0.b0.p0(roVar.P);
                ro.this.N = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 != 1) {
                y0.h.u0(36);
                return;
            }
            switch (pt.f9191a) {
                case 9175493:
                    z.k.s(227, 198, 2, 0, 16);
                    break;
                case 9241029:
                    z.k.s(227, 198, 2, 0, 17);
                    break;
                case 9306565:
                    z.k.s(227, 198, 2, 0, 18);
                    break;
                case 13894086:
                    z.k.s(227, 198, 2, 0, 19);
                    break;
            }
            z.k.s(227, 144, 2, 48, 0);
            z.k.s(227, 144, 2, 18, 0);
            ro roVar2 = ro.this;
            roVar2.r3(roVar2.M.b(6, 0));
            ro roVar3 = ro.this;
            roVar3.t3(roVar3.M.b(5, 0));
            ro roVar4 = ro.this;
            roVar4.x3(roVar4.M.b(4, 0));
            ro roVar5 = ro.this;
            roVar5.v3(roVar5.M.b(12, 0));
            ro roVar6 = ro.this;
            roVar6.w3(roVar6.M.b(13, 0));
            ro roVar7 = ro.this;
            roVar7.z3(roVar7.M.b(7, 0));
            ro roVar8 = ro.this;
            roVar8.y3(roVar8.M.b(10, 20));
            ro roVar9 = ro.this;
            roVar9.p3(roVar9.M.b(11, 36));
            if (App.c().getResources().getConfiguration().orientation == 1) {
                ro roVar10 = ro.this;
                roVar10.q3(4 | ((roVar10.M.b(14, 0) << 7) & 128) | ((ro.this.M.b(15, 0) << 6) & 64) | ((ro.this.M.b(16, 0) << 5) & 32) | ((ro.this.M.b(17, 0) << 4) & 16) | ((ro.this.M.b(18, 0) << 3) & 8) | ((ro.this.M.b(19, 0) << 1) & 2) | (ro.this.M.b(20, 0) & 1));
            } else {
                ro roVar11 = ro.this;
                roVar11.q3(((ro.this.M.b(17, 0) << 4) & 16) | ((roVar11.M.b(14, 0) << 7) & 128) | ((ro.this.M.b(15, 0) << 6) & 64) | ((ro.this.M.b(16, 0) << 5) & 32) | ((ro.this.M.b(18, 0) << 3) & 8) | ((ro.this.M.b(19, 0) << 1) & 2) | (ro.this.M.b(20, 0) & 1));
            }
            if (ro.this.M.b(8, 0) != 0 && SystemProperties.getInt("persist.sys.width", 0) != ro.this.M.b(8, 0)) {
                SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(ro.this.M.b(8, 0))));
            }
            ro roVar12 = ro.this;
            roVar12.u3(roVar12.M.b(8, 0));
            if (ro.this.M.b(9, 0) != 0 && SystemProperties.getInt("persist.sys.height", 0) != ro.this.M.b(9, 0)) {
                SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(ro.this.M.b(9, 0))));
            }
            ro roVar13 = ro.this;
            roVar13.s3(roVar13.M.b(9, 0));
            if (o1.u.S(a.b.Q) || ro.this.f9942i == 3) {
                return;
            }
            y0.h.u0(ro.f9925b0);
            z.k.s(227, 130, 3, 0, 0, 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.M.a();
        u0.c.f17381m.a(this.O, 1);
        y0.g.f18105t.a(this.f9950q, 1);
        y0.g.f18096k.a(new b());
        h0.d.f2523a.a(this.f9946m, 1);
        u0.c.f17369a.a(this.f9948o, 1);
        l0.b0.a(this.f9945l);
        u0.c.f17394z.a(this.f9943j, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8835l = 1;
        otVar.f8838o = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 18) {
            int i4 = i2 + 2;
            if (this.f9942i != bArr[i4]) {
                byte b3 = bArr[i4];
                this.f9942i = b3;
                if (b3 == 3 && !o1.u.S(a.b.Q)) {
                    o1.u.f(a.b.R);
                }
            }
            st.z0(109, bArr[i4] & 255);
        }
        if (b2 == 32) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f9936c = b4 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f9937d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f9936c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f9935b = i5;
                    break;
                }
                i5++;
            }
            int i7 = this.f9936c;
            if (i7 == 19) {
                for (int i8 = 0; i8 < (b5 & 255); i8++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                return;
            }
            if (i7 == 20) {
                for (int i9 = 0; i9 < (b5 & 255); i9++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            if (i7 == 32) {
                if ((b5 & 255) != 1 || o1.u.a0()) {
                    return;
                }
                o1.u.z();
                return;
            }
            int i10 = b5 & 255;
            if (i10 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    return;
                }
                return;
            } else {
                if (i10 == 0) {
                    int i11 = this.f9935b;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f9935b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 39) {
            int i12 = i2 + 2;
            st.z0(10, (bArr[i12] >> 7) & 1);
            st.z0(11, (bArr[i12] >> 6) & 1);
            st.z0(12, (bArr[i12] >> 5) & 1);
            st.z0(13, (bArr[i12] >> 4) & 1);
            st.z0(62, (bArr[i12] >> 2) & 1);
            st.z0(65, (bArr[i12] >> 1) & 1);
            st.z0(16, (bArr[i12] >> 0) & 1);
            int i13 = i2 + 3;
            st.z0(18, (bArr[i13] >> 7) & 1);
            st.z0(19, (bArr[i13] >> 6) & 1);
            st.z0(20, (bArr[i13] >> 5) & 1);
            st.z0(49, (bArr[i13] >> 4) & 1);
            st.z0(21, (bArr[i13] >> 0) & 15);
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
            } else if (i15 == 127) {
                st.z0(27, -1);
            } else if (i15 != 255) {
                st.z0(27, i15);
            } else {
                st.z0(27, -3);
            }
            if (i17 == 0) {
                st.z0(28, -2);
            } else if (i17 == 127) {
                st.z0(28, -1);
            } else if (i17 != 255) {
                st.z0(28, i17);
            } else {
                st.z0(28, -3);
            }
            int i18 = i2 + 6;
            st.z0(33, (bArr[i18] >> 3) & 1);
            st.z0(66, (bArr[i18] >> 1) & 1);
            st.z0(37, (bArr[i18] >> 0) & 1);
            st.z0(31, (bArr[i18] >> 5) & 1);
            st.z0(32, (bArr[i18] >> 4) & 1);
            int i19 = i2 + 7;
            st.z0(29, (bArr[i19] >> 4) & 15);
            st.z0(30, (bArr[i19] >> 0) & 15);
            int i20 = i2 + 8;
            st.z0(53, (bArr[i20] >> 5) & 1);
            st.z0(17, (bArr[i20] >> 4) & 1);
            int i21 = i2 + 9;
            st.z0(22, (bArr[i21] >> 7) & 1);
            st.z0(23, (bArr[i21] >> 6) & 1);
            st.z0(24, (bArr[i21] >> 5) & 1);
            st.z0(50, (bArr[i21] >> 4) & 1);
            int i22 = i2 + 11;
            st.z0(88, (bArr[i22] >> 0) & 15);
            st.z0(89, (bArr[i22] >> 4) & 15);
            int i23 = i2 + 12;
            st.z0(67, (bArr[i23] >> 7) & 1);
            st.z0(46, (bArr[i23] >> 6) & 1);
            st.z0(47, (bArr[i23] >> 5) & 1);
            st.z0(43, (bArr[i23] >> 4) & 1);
            st.z0(82, (bArr[i23] >> 3) & 1);
            st.z0(83, (bArr[i23] >> 2) & 1);
            st.z0(81, (bArr[i23] >> 1) & 1);
            st.z0(85, (bArr[i23] >> 0) & 1);
            int i24 = i2 + 13;
            int i25 = bArr[i24] & 255;
            if (i25 == 0) {
                st.z0(40, -2);
            } else if (i25 == 127) {
                st.z0(40, -1);
            } else if (i25 != 255) {
                st.z0(40, bArr[i24] & 255);
            } else {
                st.z0(40, -3);
            }
            int i26 = i2 + 14;
            int i27 = bArr[i26] & 255;
            if (i27 == 0) {
                st.z0(41, -2);
            } else if (i27 == 127) {
                st.z0(41, -1);
            } else if (i27 != 255) {
                st.z0(41, bArr[i26] & 255);
            } else {
                st.z0(41, -3);
            }
            int i28 = i2 + 15;
            st.z0(42, (bArr[i28] >> 3) & 1);
            st.z0(44, (bArr[i28] >> 0) & 7);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 10752);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            int i29 = i2 + 2;
            l0.c0.a((bArr[i29] >> 5) & 1, (bArr[i29] >> 4) & 1, 0);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.o1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.o1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.o1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.o1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i30 = i2 + 2;
                int i31 = bArr[i30] & 255;
                int i32 = i2 + 3;
                int i33 = bArr[i32] & 255;
                int i34 = i2 + 4;
                int i35 = bArr[i34] & 255;
                int i36 = i2 + 5;
                int i37 = bArr[i36] & 255;
                if (i31 == 0 && i33 == 0 && i35 == 0 && i37 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i31 || l0.c0.f13058h != i33 || l0.c0.f13059i != i35 || l0.c0.f13060j != i37) && this.f9939f == 1 && this.f9938e == 0 && !o1.u.a0()) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 8;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i31;
                l0.c0.f13058h = i33;
                l0.c0.f13059i = i35;
                l0.c0.f13060j = i37;
                u0.d.D2(l0.c0.o1(bArr[i30] & 255));
                u0.d.E2(l0.c0.o1(bArr[i32] & 255));
                u0.d.F2(l0.c0.o1(bArr[i34] & 255));
                u0.d.G2(l0.c0.o1(bArr[i36] & 255));
                break;
            case 36:
                int i38 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i38 >> 6) & 1);
                    st.z0(1, (i38 >> 7) & 1);
                } else {
                    st.z0(2, (i38 >> 7) & 1);
                    st.z0(1, (i38 >> 6) & 1);
                }
                st.z0(4, (i38 >> 5) & 1);
                st.z0(3, (i38 >> 4) & 1);
                st.z0(5, (i38 >> 3) & 1);
                st.z0(0, (i38 >> 2) & 1);
                int i39 = i2 + 3;
                st.z0(118, (bArr[i39] >> 4) & 1);
                st.z0(119, (bArr[i39] >> 5) & 1);
                st.z0(120, (bArr[i39] >> 6) & 1);
                if (this.f9938e != ((bArr[i39] >> 0) & 1)) {
                    int i40 = (bArr[i39] >> 0) & 1;
                    this.f9938e = i40;
                    if (u0.b.f17352r0 == 0) {
                        if (i40 == 1) {
                            if (!o1.u.a0()) {
                                st.z0(132, 1);
                                this.f9940g = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f9941h = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i40 == 0) {
                            if (this.f9940g && o1.u.a0()) {
                                y0.h.t0(this.f9941h);
                                st.z0(132, 0);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.f9940g = false;
                        }
                    }
                }
                if (this.f9939f != ((bArr[i39] >> 5) & 1)) {
                    int i41 = (bArr[i39] >> 5) & 1;
                    this.f9939f = i41;
                    if (i41 == 1 && this.f9938e == 0 && this.N == 5 && !o1.u.a0()) {
                        u0.d.C2(1);
                    } else {
                        u0.d.C2(0);
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.M.j();
        u0.c.f17381m.d(this.O);
        l0.b0.p0(this.P);
        y0.g.f18105t.d(this.f9950q);
        h0.d.f2523a.d(this.f9946m);
        u0.c.f17369a.d(this.f9948o);
        l0.b0.o0(this.f9945l);
        u0.c.f17394z.d(this.f9943j);
        y0.g.f18096k.d(new c());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 133) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if ((iArr[0] & 255) == 254) {
                z3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 253) {
                y3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 252) {
                p3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 251) {
                r3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 250) {
                v3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 249) {
                w3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 248) {
                q3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 2) {
                t3(iArr[1]);
                return;
            }
            if ((iArr[0] & 255) == 1) {
                x3(iArr[1]);
                return;
            } else if ((iArr[0] & 255) != 8 || (iArr[1] & 255) != 18) {
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                return;
            } else {
                o1.u.z();
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 1) {
            z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 2) {
            if (iArr[0] == 1) {
                if (!SystemProperties.getBoolean("persist.lesc.video.ignore", false)) {
                    y0.h.u0(f9924a0);
                }
                int i3 = h0.c.E;
                if ((i3 == 3 || i3 == 4 || i3 == 5) && !this.f9953t) {
                    a3(true);
                }
            } else {
                this.f9947n = 15;
            }
            z.k.s(227, 130, 3, iArr[0], iArr[1], 0);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 5) {
            u3(iArr[0]);
            s3(iArr[1]);
            return;
        }
        if (i2 == 6) {
            if (pt.U == 1) {
                o1.x.x(pt.f9201f, 1001, iArr[0]);
                return;
            }
            return;
        }
        if (i2 != 1038) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "C_CMD_JAHUAR_LZ  ints[0] = " + iArr[0] + "-----------  ints[1] = " + iArr[1]);
        int i4 = iArr[0];
        if (i4 == 1) {
            z.k.s(227, 248, 2, 0, iArr[1]);
            this.R = 0;
            if (iArr[1] == 1) {
                this.Q = 0;
                l0.b0.a(this.S);
                return;
            } else {
                if (iArr[1] == 0) {
                    this.Q = 0;
                    l0.b0.o0(this.S);
                    return;
                }
                return;
            }
        }
        if (i4 == 2) {
            z.k.s(227, 248, 2, 1, iArr[1]);
            this.R = 1;
            if (iArr[1] == 1) {
                this.Q = 0;
                l0.b0.a(this.S);
                return;
            } else {
                if (iArr[1] == 0) {
                    this.Q = 0;
                    l0.b0.o0(this.S);
                    return;
                }
                return;
            }
        }
        if (i4 == 3) {
            z.k.s(227, 131, 2, 86, iArr[1]);
            return;
        }
        if (i4 == 4) {
            z.k.s(227, 131, 2, 84, iArr[1]);
        } else {
            if (i4 != 5) {
                return;
            }
            if (iArr[1] == 0 && !o1.u.a0()) {
                o1.u.z();
            }
            z.k.s(227, 131, 2, 90, iArr[1]);
        }
    }

    public final void a3(boolean z2) {
        if (u0.b.f17301a0 == 0) {
            return;
        }
        n1.b bVarP = a.f.p();
        LogType logType = LogType.CANBUS;
        bVarP.t(logType, "SoundChangeTo 1111111=== " + this.f9953t);
        if (this.f9953t == z2) {
            return;
        }
        this.f9953t = z2;
        a.f.p().t(logType, "SoundChangeTo 222222=== " + this.f9953t);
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

    public final void p3(int i2) {
        st.z0(114, i2);
        f9925b0 = i2;
        int iB = this.M.b(11, 36);
        int i3 = f9925b0;
        if (iB != i3) {
            this.M.g(11, i3);
        }
    }

    public final void q3(int i2) {
        st.z0(125, (i2 >> 7) & 1);
        st.z0(126, (i2 >> 6) & 1);
        st.z0(127, (i2 >> 5) & 1);
        st.z0(128, (i2 >> 4) & 1);
        st.z0(129, (i2 >> 3) & 1);
        st.z0(130, (i2 >> 1) & 1);
        st.z0(131, (i2 >> 0) & 1);
        int i3 = App.c().getResources().getConfiguration().orientation == 1 ? i2 | 4 : i2 & 251;
        z.k.s(227, 198, 2, 4, i3);
        f9928e0 = (i3 >> 7) & 1;
        int iB = this.M.b(14, 0);
        int i4 = f9928e0;
        if (iB != i4) {
            this.M.g(14, i4);
        }
        f9929f0 = (i3 >> 6) & 1;
        int iB2 = this.M.b(15, 0);
        int i5 = f9929f0;
        if (iB2 != i5) {
            this.M.g(15, i5);
        }
        f9930g0 = (i3 >> 5) & 1;
        int iB3 = this.M.b(16, 0);
        int i6 = f9930g0;
        if (iB3 != i6) {
            this.M.g(16, i6);
        }
        f9931h0 = (i3 >> 4) & 1;
        int iB4 = this.M.b(17, 0);
        int i7 = f9931h0;
        if (iB4 != i7) {
            this.M.g(17, i7);
        }
        f9932i0 = (i3 >> 3) & 1;
        int iB5 = this.M.b(18, 0);
        int i8 = f9932i0;
        if (iB5 != i8) {
            this.M.g(18, i8);
        }
        f9933j0 = (i3 >> 1) & 1;
        int iB6 = this.M.b(19, 0);
        int i9 = f9933j0;
        if (iB6 != i9) {
            this.M.g(19, i9);
        }
        f9934k0 = (i3 >> 0) & 1;
        int iB7 = this.M.b(20, 0);
        int i10 = f9934k0;
        if (iB7 != i10) {
            this.M.g(20, i10);
        }
    }

    public final void r3(int i2) {
        st.z0(117, i2);
        W = i2;
        int iB = this.M.b(6, 0);
        int i3 = W;
        if (iB != i3) {
            this.M.g(6, i3);
            SystemProperties.set("persist.sys.penneltype", String.format(Locale.US, "%d", Integer.valueOf(W)));
        }
    }

    public final void s3(int i2) {
        st.z0(112, 65535 & i2);
        Z = i2;
        if (this.M.b(9, 0) != Z) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(Z)));
            this.M.g(9, Z);
        }
    }

    public final void t3(int i2) {
        st.z0(116, i2);
        V = i2;
        z.k.s(227, 198, 2, 2, i2);
        int iB = this.M.b(5, 0);
        int i3 = V;
        if (iB != i3) {
            this.M.g(5, i3);
        }
    }

    public final void u3(int i2) {
        st.z0(111, 65535 & i2);
        Y = i2;
        if (this.M.b(8, 0) != Y) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(Y)));
            this.M.g(8, Y);
        }
    }

    public final void v3(int i2) {
        st.z0(121, i2);
        if (!st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") && !st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
            z.k.s(227, 168, 5, i2, 0, 0, 0, 0);
        }
        f9926c0 = i2;
        int iB = this.M.b(12, 0);
        int i3 = f9926c0;
        if (iB != i3) {
            this.M.g(12, i3);
        }
    }

    public final void w3(int i2) {
        st.z0(122, i2);
        f9927d0 = i2;
        z.k.s(227, 198, 2, 3, i2);
        int iB = this.M.b(13, 0);
        int i3 = f9927d0;
        if (iB != i3) {
            this.M.g(13, i3);
        }
    }

    public final void x3(int i2) {
        st.z0(115, i2);
        U = i2;
        z.k.s(227, 198, 2, 1, i2);
        int iB = this.M.b(4, 0);
        int i3 = U;
        if (iB != i3) {
            this.M.g(4, i3);
        }
    }

    public final void y3(int i2) {
        st.z0(113, i2);
        f9924a0 = i2;
        int iB = this.M.b(10, 20);
        int i3 = f9924a0;
        if (iB != i3) {
            this.M.g(10, i3);
        }
    }

    public final void z3(int i2) {
        st.z0(110, i2);
        X = i2;
        f1.q qVarE = f1.o.g().e(15);
        if (qVarE != null && (qVarE instanceof f1.l)) {
            int i3 = X;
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
        int iB = this.M.b(7, 0);
        int i4 = X;
        if (iB != i4) {
            this.M.g(7, i4);
        }
    }
}
