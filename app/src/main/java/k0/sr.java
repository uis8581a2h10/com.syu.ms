package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class sr extends nt {
    public static int A = 0;
    public static int B = 0;
    public static int C = 255;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f10368z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10370c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10371d = {new int[]{2, 7}, new int[]{3, 8}, new int[]{4, 5}, new int[]{5, 6}, new int[]{6, 1}, new int[]{7, 55}, new int[]{11, 54}, new int[]{12, 55}, new int[]{14, 3}, new int[]{15, 4}, new int[]{16, 29}, new int[]{17, 34}, new int[]{18, 35}, new int[]{19, 32}, new int[]{20, 33}, new int[]{21, 34}, new int[]{22, 32}, new int[]{23, 33}, new int[]{24, 35}, new int[]{25, 80}, new int[]{26, 81}, new int[]{27, 16}, new int[]{32, 12}, new int[]{33, 7}, new int[]{34, 8}, new int[]{35, 18}, new int[]{36, 26}, new int[]{37, 13}, new int[]{38, 5}, new int[]{39, 6}, new int[]{40, 0}, new int[]{41, 12}, new int[]{42, 7}, new int[]{43, 8}, new int[]{44, 18}, new int[]{45, 1}, new int[]{46, 2}, new int[]{47, -1}, new int[]{48, 2}, new int[]{49, 34}, new int[]{50, 35}, new int[]{51, 32}, new int[]{52, 33}, new int[]{53, 29}, new int[]{54, 2}, new int[]{55, 2}, new int[]{56, 68}, new int[]{57, 67}, new int[]{64, -1}, new int[]{65, -1}, new int[]{96, 49}, new int[]{97, 40}, new int[]{98, 41}, new int[]{99, 42}, new int[]{100, 43}, new int[]{101, 44}, new int[]{102, 45}, new int[]{103, 46}, new int[]{104, 47}, new int[]{105, 48}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10372e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10373f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10374g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10375h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10376i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10377j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10378k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o1.g0 f10379l = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f10380m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f10381n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f10382o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10383p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f10384q = new f();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10385r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10386s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f10387t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10388u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10389v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f10390w = new g();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10391x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f10392y = new h();

    public class a implements o1.p {
        public a() {
        }

        @Override // o1.p
        public void d(Object obj) {
            sr srVar = sr.this;
            int i2 = srVar.f10385r;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                srVar.f10385r = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    srVar.b3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (srVar.f10387t) {
                    srVar.b3(false);
                }
            }
        }
    }

    public class b implements o1.p {
        public b() {
        }

        @Override // o1.p
        public void d(Object obj) {
            sr srVar = sr.this;
            int i2 = srVar.f10385r;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                srVar.f10385r = i3;
                int i4 = h0.c.E;
                if (i4 == 3 || i4 == 4 || i4 == 5) {
                    return;
                }
                if (u0.b.D == 13) {
                    srVar.b3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                } else if (srVar.f10387t) {
                    srVar.b3(false);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13 || o1.u.S(a.b.Q)) {
                int i2 = h0.c.E;
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    sr.this.b3(true);
                } else {
                    sr.this.b3(false);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = sr.C;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    n1.b bVarP = a.f.p();
                    LogType logType = LogType.CANBUS;
                    bVarP.t(logType, "DataMain.sAppId 22222222222222 = " + u0.b.D);
                    a.f.p().t(logType, "appId_prev 3333333333333 = " + sr.C);
                    sr srVar = sr.this;
                    if (srVar.f10387t) {
                        srVar.b3(false);
                    }
                }
                sr.C = u0.b.D;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 162, 1, 2);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sr.this.f10383p = y0.f.Q0;
            a.f.p().t(LogType.CANBUS, "mCarSendNaviSound DataSound.sNaviSoundOn= " + y0.f.Q0);
            if (u0.b.D == 13) {
                sr.this.b3(y0.f.T0 == 1 || y0.f.Q0 == 1);
                return;
            }
            sr srVar = sr.this;
            if (srVar.f10387t) {
                srVar.b3(false);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(sr.this.f10392y);
            sr.this.f10389v = 5;
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sr srVar = sr.this;
            int i2 = srVar.f10389v - 1;
            srVar.f10389v = i2;
            if (i2 <= 0) {
                l0.b0.p0(srVar.f10392y);
                sr.this.f10389v = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 113);
                sr srVar2 = sr.this;
                srVar2.f3(srVar2.f10379l.b(1, 0), sr.this.f10379l.b(1, 0), sr.this.f10379l.b(1, 0));
                if (App.c().getResources().getConfiguration().orientation == 1) {
                    sr.this.f10391x = SystemProperties.getInt("sys.lsec.navi_bar_height", 144);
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
        this.f10379l.a();
        u0.c.f17381m.a(this.f10390w, 1);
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
        y0.g.f18105t.a(this.f10384q, 1);
        y0.g.f18096k.a(new a());
        h0.d.f2523a.a(this.f10380m, 1);
        u0.c.f17369a.a(this.f10381n, 1);
        u0.c.f17372d.a(this.f10382o, 0);
        if (pt.f9191a == 12911048 && g.f.n(13)) {
            if (SystemProperties.getInt("sys.fyt.cvbs_2.bus_width", 0) != 4) {
                SystemProperties.set("sys.fyt.cvbs_2.bus_width", "4");
                st.s0();
            }
            if (!SystemProperties.get("persist.lesc.customer_platform").equals("8918L")) {
                SystemProperties.set("persist.lesc.customer_platform", "8918L");
                st.s0();
            }
            if (SystemProperties.getBoolean("persist.lsec.c8918L.dual_port", true)) {
                SystemProperties.set("persist.lsec.c8918L.dual_port", "false");
                st.s0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x013f  */
    /* JADX WARN: Code duplicated, block: B:42:0x014e  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x016f  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f10370c = b3 & 255;
            int i13 = 0;
            while (true) {
                iArr = this.f10371d;
                if (i13 >= iArr.length) {
                    break;
                }
                int i14 = this.f10370c;
                if (i14 == iArr[i13][0]) {
                    if (i14 == 0) {
                        break;
                    }
                    this.f10369b = i13;
                    break;
                }
                i13++;
            }
            int i15 = this.f10370c;
            if (i15 == 25) {
                for (int i16 = 0; i16 < (b4 & 255); i16++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            if (i15 == 26) {
                for (int i17 = 0; i17 < (b4 & 255); i17++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                return;
            }
            if (i15 != 33) {
                if (i15 != 34) {
                    if (i15 != 42) {
                        if (i15 != 43) {
                            if (i15 != 47) {
                                if (i15 == 64) {
                                    if ((b4 & 255) == 1) {
                                        if (o1.u.S("com.syu.fourcamera2")) {
                                            c.f.e().c(614);
                                            return;
                                        } else {
                                            c.f.e().c(590);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                int i18 = b4 & 255;
                                if (i18 != 0) {
                                    if (i13 < iArr.length) {
                                        l0.b0.l0(iArr[i13][1], 0);
                                        return;
                                    }
                                    return;
                                } else {
                                    if (i18 == 0) {
                                        int i19 = this.f10369b;
                                        if (i19 < iArr.length && i19 != 255) {
                                            l0.b0.l0(iArr[i19][1], 1);
                                        }
                                        this.f10369b = 255;
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
                for (int i20 = 0; i20 < (b4 & 255); i20++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                return;
            }
            for (int i21 = 0; i21 < (b4 & 255); i21++) {
                l0.b0.l0(7, 0);
            }
            l0.b0.l0(7, 1);
            return;
        }
        if (b2 == 26) {
            int i22 = bArr[i2 + 2] & 255;
            int i23 = bArr[i2 + 3] & 255;
            int i24 = bArr[i2 + 4] & 255;
            int i25 = bArr[i2 + 5] & 255;
            int i26 = bArr[i2 + 6] & 255;
            st.z0(10, (i22 >> 0) & 1);
            st.z0(11, (i22 >> 1) & 1);
            st.z0(62, (i22 >> 2) & 1);
            st.z0(13, (i22 >> 3) & 3);
            st.z0(16, (i22 >> 5) & 1);
            st.z0(65, (i22 >> 6) & 1);
            st.z0(12, (i22 >> 7) & 1);
            st.z0(21, (i23 >> 0) & 15);
            st.z0(25, (i23 >> 4) & 15);
            int i27 = i24 & 15;
            if (i27 != 15) {
                switch (i27) {
                    case 1:
                        i4 = 0;
                        i6 = 0;
                        i7 = 0;
                        i5 = 1;
                        break;
                    case 2:
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i4 = 1;
                        break;
                    case 3:
                        i6 = 0;
                        i7 = 0;
                        i4 = 1;
                        i5 = 1;
                        break;
                    case 4:
                        i4 = 0;
                        i5 = 0;
                        i7 = 0;
                        i6 = 1;
                        break;
                    case 5:
                        i4 = 0;
                        i7 = 0;
                        i5 = 1;
                        i6 = i5;
                        break;
                    case 6:
                        i5 = 0;
                        i7 = 0;
                        i4 = 1;
                        i6 = 1;
                        break;
                    case 7:
                        i7 = 0;
                        i4 = 1;
                        i5 = 1;
                        i6 = i5;
                        break;
                    default:
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        break;
                }
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i5);
            st.z0(20, i6);
            st.z0(49, i7);
            int i28 = (i24 >> 4) & 15;
            if (i28 != 15) {
                switch (i28) {
                    case 1:
                        i8 = 0;
                        i10 = 0;
                        i11 = 0;
                        i9 = 1;
                        break;
                    case 2:
                        i9 = 0;
                        i10 = 0;
                        i11 = 0;
                        i8 = 1;
                        break;
                    case 3:
                        i10 = 0;
                        i11 = 0;
                        i8 = 1;
                        i9 = 1;
                        break;
                    case 4:
                        i8 = 0;
                        i9 = 0;
                        i11 = 0;
                        i10 = 1;
                        break;
                    case 5:
                        i8 = 0;
                        i11 = 0;
                        i9 = 1;
                        i10 = i9;
                        break;
                    case 6:
                        i9 = 0;
                        i11 = 0;
                        i8 = 1;
                        i10 = 1;
                        break;
                    case 7:
                        i11 = 0;
                        i8 = 1;
                        i9 = 1;
                        i10 = i9;
                        break;
                    default:
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        i11 = 0;
                        break;
                }
            } else {
                i8 = 0;
                i9 = 0;
                i10 = 0;
                i11 = 1;
            }
            st.z0(22, i8);
            st.z0(23, i9);
            st.z0(24, i10);
            st.z0(50, i11);
            if (i25 == 0) {
                st.z0(27, -2);
            } else if (i25 == 63) {
                st.z0(27, -3);
            } else if (i25 == 255 || i25 <= 1 || i25 > 37) {
                st.z0(27, -1);
            } else {
                st.z0(27, (i25 * 5) + 135);
            }
            if (i26 == 0) {
                st.z0(28, -2);
            } else if (i26 == 63) {
                st.z0(28, -3);
            } else if (i26 == 255 || i26 <= 1 || i26 > 37) {
                st.z0(28, -1);
            } else {
                st.z0(28, (i26 * 5) + 135);
            }
            int i29 = i2 + 7;
            st.z0(29, (bArr[i29] >> 0) & 3);
            st.z0(30, (bArr[i29] >> 2) & 3);
            st.z0(31, (bArr[i29] >> 4) & 3);
            st.z0(32, (bArr[i29] >> 5) & 3);
            int i30 = i2 + 8;
            st.z0(34, (bArr[i30] >> 0) & 1);
            st.z0(80, (bArr[i30] >> 1) & 1);
            st.z0(79, (bArr[i30] >> 2) & 1);
            st.z0(53, (bArr[i30] >> 3) & 1);
            return;
        }
        if (b2 == 41) {
            st.j(bArr[i2 + 3], 0, (bArr[i2 + 2] & 1) == 1 ? 0 : 1, 50);
            return;
        }
        if (b2 == 64) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            int i31 = i2 + 4;
            byte b7 = bArr[i31];
            int i32 = i2 + 5;
            byte b8 = bArr[i32];
            int i33 = i2 + 6;
            byte b9 = bArr[i33];
            int i34 = i2 + 7;
            byte b10 = bArr[i34];
            byte b11 = bArr[i2 + 8];
            int i35 = i2 + 9;
            byte b12 = bArr[i35];
            int i36 = i2 + 10;
            byte b13 = bArr[i36];
            int i37 = i2 + 11;
            byte b14 = bArr[i37];
            int i38 = i2 + 12;
            byte b15 = bArr[i38];
            if (this.f10374g != b6) {
                this.f10374g = b6;
                if (b6 == 1) {
                    pt.f9199e.a(0, ((((bArr[i31] << 8) & 65280) | (bArr[i32] & 255)) * a.f.w()) / 4096, ((((bArr[i33] << 8) & 65280) | (bArr[i34] & 255)) * (a.f.i() + this.f10391x)) / 4096);
                    pt.f9199e.i(0, 0);
                } else if (b6 == 0) {
                    pt.f9199e.i(1, 0);
                    pt.f9199e.h(0);
                }
            } else if (b6 == 1) {
                pt.f9199e.j(0, ((((bArr[i31] << 8) & 65280) | (bArr[i32] & 255)) * a.f.w()) / 4096, ((((bArr[i33] << 8) & 65280) | (bArr[i34] & 255)) * (a.f.i() + this.f10391x)) / 4096);
                pt.f9199e.i(2, 0);
            }
            if (this.f10375h == b11) {
                if (b11 == 1) {
                    pt.f9199e.j(1, ((((bArr[i35] << 8) & 65280) | (bArr[i36] & 255)) * a.f.w()) / 4096, ((((bArr[i37] << 8) & 65280) | (bArr[i38] & 255)) * (a.f.i() + this.f10391x)) / 4096);
                    pt.f9199e.i(2, 1);
                    return;
                }
                return;
            }
            this.f10375h = b11;
            if (b11 == 1) {
                pt.f9199e.a(1, ((((bArr[i35] << 8) & 65280) | (bArr[i36] & 255)) * a.f.w()) / 4096, ((((bArr[i37] << 8) & 65280) | (bArr[i38] & 255)) * (a.f.i() + this.f10391x)) / 4096);
                pt.f9199e.i(5, 1);
                return;
            } else {
                if (b11 == 0) {
                    pt.f9199e.i(6, 1);
                    pt.f9199e.h(1);
                    return;
                }
                return;
            }
        }
        if (b2 == 104) {
            u0.d.R2(l0.c0.H1(bArr[i2 + 6] & 255));
            u0.d.S2(l0.c0.H1(bArr[i2 + 7] & 255));
            u0.d.T2(l0.c0.H1(bArr[i2 + 8] & 255));
            u0.d.U2(l0.c0.H1(bArr[i2 + 9] & 255));
            int i39 = i2 + 2;
            int i40 = bArr[i39] & 255;
            int i41 = i2 + 3;
            int i42 = bArr[i41] & 255;
            int i43 = i2 + 4;
            int i44 = bArr[i43] & 255;
            int i45 = i2 + 5;
            int i46 = bArr[i45] & 255;
            if (i40 == 255 && i42 == 255 && i44 == 255 && i46 == 255) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i40 || l0.c0.f13058h != i42 || l0.c0.f13059i != i44 || l0.c0.f13060j != i46) && this.f10372e == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 8;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i40;
            l0.c0.f13058h = i42;
            l0.c0.f13059i = i44;
            l0.c0.f13060j = i46;
            u0.d.D2(l0.c0.H1(bArr[i39] & 255));
            u0.d.E2(l0.c0.H1(bArr[i41] & 255));
            u0.d.F2(l0.c0.H1(bArr[i43] & 255));
            u0.d.G2(l0.c0.H1(bArr[i45] & 255));
            return;
        }
        if (b2 == 113) {
            String str = ((int) bArr[i2 + 3]) + (((int) bArr[i2 + 2]) + ProxyProperties.LOCAL_EXCL_LIST);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("_20");
            int i47 = i2 + 4;
            sb.append(bArr[i47] / 10);
            sb.append(ProxyProperties.LOCAL_EXCL_LIST);
            sb.append(bArr[i47] % 10);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append("_");
            int i48 = i2 + 5;
            sb2.append(bArr[i48] / 10);
            sb2.append(ProxyProperties.LOCAL_EXCL_LIST);
            sb2.append(bArr[i48] % 10);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append("_");
            int i49 = i2 + 6;
            sb3.append(bArr[i49] / 10);
            sb3.append(ProxyProperties.LOCAL_EXCL_LIST);
            sb3.append(bArr[i49] % 10);
            st.M(sb3.toString() + "_V" + ((int) bArr[i2 + 8]) + ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 9]) + ProxyProperties.LOCAL_EXCL_LIST + ((int) bArr[i2 + 10]));
            return;
        }
        if (b2 != 35) {
            if (b2 != 36) {
                return;
            }
            o1.x[] xVarArr = pt.f9201f;
            o1.x.C(xVarArr, 1049, new int[]{26, bArr[i2 + 2] & 255}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{1, bArr[i2 + 3] & 255}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{24, bArr[i2 + 5] & 255}, null, null);
            o1.x.C(xVarArr, 1049, new int[]{5, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255)}, null, null);
            return;
        }
        int i50 = i2 + 5;
        int i51 = bArr[i50] & 255;
        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
            st.z0(2, (i51 >> 0) & 1);
            st.z0(1, (i51 >> 1) & 1);
        } else {
            st.z0(2, (i51 >> 1) & 1);
            st.z0(1, (i51 >> 0) & 1);
        }
        st.z0(4, (i51 >> 3) & 1);
        st.z0(3, (i51 >> 2) & 1);
        st.z0(5, (i51 >> 4) & 1);
        st.z0(0, (i51 >> 5) & 1);
        st.m(bArr[i2 + 4], 0, 128, true, 127);
        int i52 = i2 + 3;
        l0.c0.N1((bArr[i52] >> 1) & 1, (bArr[i52] >> 0) & 1, (bArr[i52] >> 2) & 1);
        o1.x[] xVarArr2 = pt.f9201f;
        int i53 = i2 + 2;
        o1.x.C(xVarArr2, 1049, new int[]{3, (bArr[i53] >> 2) & 1}, null, null);
        int i54 = (bArr[i53] >> 4) & 15;
        if (i54 != 0) {
            if (i54 == 1) {
                o1.x.C(xVarArr2, 1049, new int[]{4, 3}, null, null);
                i12 = 1;
            } else if (i54 == 2) {
                o1.x.C(xVarArr2, 1049, new int[]{4, 2}, null, null);
            } else if (i54 == 3) {
                o1.x.C(xVarArr2, 1049, new int[]{4, 1}, null, null);
            }
            if (this.f10372e != i12) {
                this.f10372e = i12;
                if (u0.b.f17352r0 == 0 && pt.f9191a == 12911048) {
                    if (i12 == 1) {
                        if (!this.f10373f && !o1.u.a0()) {
                            this.f10373f = true;
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            o1.u.z();
                        }
                        u0.d.C2(0);
                    } else if (i12 == 0) {
                        if (this.f10373f && o1.u.a0()) {
                            o1.u.k();
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        this.f10373f = false;
                    }
                }
            }
            o1.x.C(xVarArr2, 1049, new int[]{11, ((((bArr[i52] >> 0) & 1) << 4) & 16) | (8 & (((bArr[i52] >> 1) & 1) << 3)) | ((((bArr[i52] >> 3) & 1) << 5) & 32) | ((((bArr[i52] >> 5) & 1) << 6) & 64) | ((((bArr[i52] >> 4) & 1) << 7) & 128) | ((bArr[i52] >> 2) & 1)}, null, null);
            o1.x.C(xVarArr2, 1049, new int[]{10, (bArr[i52] >> 7) & 1}, null, null);
            o1.x.C(xVarArr2, 1049, new int[]{12, (bArr[i52] >> 6) & 1}, null, null);
            o1.x.C(xVarArr2, 1049, new int[]{27, (bArr[i53] >> 3) & 1}, null, null);
            o1.x.C(xVarArr2, 1049, new int[]{28, (bArr[i50] >> 7) & 1}, null, null);
            st.z0(98, (bArr[i53] >> 3) & 1);
        }
        o1.x.C(xVarArr2, 1049, new int[]{4, 4}, null, null);
        i12 = 0;
        if (this.f10372e != i12) {
            this.f10372e = i12;
            if (u0.b.f17352r0 == 0) {
                if (i12 == 1) {
                    if (!this.f10373f) {
                        this.f10373f = true;
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                    }
                    u0.d.C2(0);
                } else if (i12 == 0) {
                    if (this.f10373f) {
                        o1.u.k();
                        a.i.a0(350L);
                        SystemProperties.set("persist.lesc.video.ignore", "false");
                    }
                    this.f10373f = false;
                }
            }
        }
        o1.x.C(xVarArr2, 1049, new int[]{11, ((((bArr[i52] >> 0) & 1) << 4) & 16) | (8 & (((bArr[i52] >> 1) & 1) << 3)) | ((((bArr[i52] >> 3) & 1) << 5) & 32) | ((((bArr[i52] >> 5) & 1) << 6) & 64) | ((((bArr[i52] >> 4) & 1) << 7) & 128) | ((bArr[i52] >> 2) & 1)}, null, null);
        o1.x.C(xVarArr2, 1049, new int[]{10, (bArr[i52] >> 7) & 1}, null, null);
        o1.x.C(xVarArr2, 1049, new int[]{12, (bArr[i52] >> 6) & 1}, null, null);
        o1.x.C(xVarArr2, 1049, new int[]{27, (bArr[i53] >> 3) & 1}, null, null);
        o1.x.C(xVarArr2, 1049, new int[]{28, (bArr[i50] >> 7) & 1}, null, null);
        st.z0(98, (bArr[i53] >> 3) & 1);
    }

    @Override // k0.nt
    public void W2() {
        this.f10379l.j();
        u0.c.f17381m.d(this.f10390w);
        l0.b0.p0(this.f10392y);
        y0.g.f18105t.d(this.f10384q);
        h0.d.f2523a.d(this.f10380m);
        u0.c.f17369a.d(this.f10381n);
        u0.c.f17372d.d(this.f10382o);
        y0.g.f18096k.d(new b());
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 102) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 162, 1, iArr[0]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 164, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            f3(iArr[0], iArr[1], iArr[2]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 165, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 == 6) {
            if (pt.U == 1) {
                o1.x.x(pt.f9201f, 1001, iArr[0]);
                return;
            }
            return;
        }
        if (i2 != 1040) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CMD_6606 --- " + o1.b0.e(iArr, 0, iArr.length));
        if (iArr[0] != 0) {
            return;
        }
        int i3 = iArr[1];
        if (i3 == 1) {
            if (iArr[2] == 1) {
                a3(84);
                return;
            } else {
                if (iArr[2] == 2) {
                    a3(85);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            if (iArr[2] == 1) {
                a3(80);
                return;
            } else {
                if (iArr[2] == 2) {
                    a3(81);
                    return;
                }
                return;
            }
        }
        if (i3 != 3) {
            if (i3 == 4) {
                a3(71);
                return;
            } else {
                if (i3 != 5) {
                    return;
                }
                a3(70);
                return;
            }
        }
        if (iArr[2] == 1) {
            a3(82);
        } else if (iArr[2] == 2) {
            a3(83);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 164, 2, i2, 1);
        a.i.a0(200L);
        z.k.s(227, 164, 2, i2, 0);
    }

    public final void b3(boolean z2) {
        if (u0.b.f17301a0 == 0 || this.f10387t == z2) {
            return;
        }
        this.f10387t = z2;
        if (z2) {
            z.k.s(227, 161, 1, 1);
        } else {
            z.k.s(227, 161, 1, 0);
        }
    }

    public final void f3(int i2, int i3, int i4) {
        st.z0(99, i2);
        st.z0(100, i2);
        st.z0(101, i2);
        f10368z = i2;
        int iB = this.f10379l.b(1, 0);
        int i5 = f10368z;
        if (iB != i5) {
            this.f10379l.g(1, i5);
        }
        A = i3;
        int iB2 = this.f10379l.b(1, 0);
        int i6 = A;
        if (iB2 != i6) {
            this.f10379l.g(1, i6);
        }
        B = i4;
        int iB3 = this.f10379l.b(1, 0);
        int i7 = B;
        if (iB3 != i7) {
            this.f10379l.g(1, i7);
        }
        z.k.s(227, 163, 3, i2, i3, i4);
    }
}
