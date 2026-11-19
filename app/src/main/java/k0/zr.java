package k0;

import android.net.ProxyProperties;
import android.opengl.GLES10;
import android.os.SystemProperties;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class zr extends nt {
    public static int A = 0;
    public static int B = 255;
    public static int C = 0;
    public static int D = 0;
    public static int E = 0;
    public static int F = 0;
    public static int G = 0;
    public static int H = 0;
    public static int I = 20;
    public static int J = 36;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13009g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13004b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13005c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13006d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13007e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13008f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13010h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f13011i = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 1}, new int[]{10, 26}, new int[]{11, 13}, new int[]{12, 6}, new int[]{14, 34}, new int[]{15, 35}, new int[]{16, 32}, new int[]{17, 33}, new int[]{18, 29}, new int[]{51, -1}, new int[]{52, 24}, new int[]{53, 22}, new int[]{54, 53}, new int[]{55, 5}, new int[]{56, 38}, new int[]{57, 18}, new int[]{61, 56}, new int[]{63, 0}, new int[]{72, 29}, new int[]{73, 32}, new int[]{74, 33}, new int[]{75, 34}, new int[]{76, 35}, new int[]{224, -1}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13012j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f13013k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f13014l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f13015m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o1.g0 f13016n = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f13017o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13018p = 7;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f13019q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f13020r = 15;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f13021s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f13022t = 9;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f13023u = 10;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f13024v = 11;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f13025w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13026x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f13027y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f13028z = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = zr.A;
            int i3 = pt.Q;
            if (i2 != i3) {
                zr.A = i3;
                if (u0.b.f17352r0 == 0) {
                    int i4 = zr.A;
                    if (i4 == 1) {
                        if (o1.u.a0()) {
                            return;
                        }
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                        float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                        zr.this.f13008f = y0.f.f18032c;
                        y0.h.t0((int) f2);
                        zr.this.f13007e = true;
                        return;
                    }
                    if (i4 == 0) {
                        if (zr.this.f13007e && o1.u.a0()) {
                            o1.u.k();
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                            y0.h.t0(zr.this.f13008f);
                            a.f.p().t(LogType.CANBUS, "Out iJumppage = " + zr.this.f13007e + " ----JumpPage.isCarUiTop() = " + o1.u.a0());
                        }
                        zr.this.f13007e = false;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 1, 53);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = zr.B;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    z.k.s(227, 198, 2, 176, 3);
                    if (zr.B == 13 && zr.F == 0) {
                        y0.h.u0(zr.J);
                    }
                }
                zr.B = u0.b.D;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zr.this.f13028z);
            zr.this.f13026x = 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zr zrVar = zr.this;
            int i2 = zrVar.f13026x - 1;
            zrVar.f13026x = i2;
            if (i2 <= 0) {
                l0.b0.p0(zrVar.f13028z);
                zr.this.f13026x = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                zr zrVar2 = zr.this;
                zrVar2.r3(zrVar2.f13016n.b(7, 0));
                zr zrVar3 = zr.this;
                zrVar3.m3(zrVar3.f13016n.b(2, 0));
                zr zrVar4 = zr.this;
                zrVar4.s3(zrVar4.f13016n.b(1, 0));
                zr zrVar5 = zr.this;
                zrVar5.q3(zrVar5.f13016n.b(15, 0));
                zr zrVar6 = zr.this;
                zrVar6.p3(zrVar6.f13016n.b(10, 20));
                zr zrVar7 = zr.this;
                zrVar7.l3(zrVar7.f13016n.b(11, 36));
                if (!o1.u.S(a.b.Q) && u0.b.D != 13) {
                    a.f.p().t(LogType.CANBUS, "HandlerSound.volSrcCmd 3333333  = " + zr.J + "----DataMain.sAppId = " + u0.b.D);
                    if (zr.F == 0) {
                        y0.h.u0(zr.J);
                    }
                }
                switch (pt.f9191a) {
                    case 7995848:
                    case 10944967:
                    case 11010503:
                    case 11076039:
                    case 11141575:
                    case 11207111:
                    case 16581063:
                        if ((st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) && SystemProperties.getBoolean("persist.lsec.c8918L.dual_port", true)) {
                            SystemProperties.set("persist.lsec.c8918L.dual_port", "false");
                        }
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
        this.f13016n.a();
        u0.c.f17381m.a(this.f13027y, 1);
        u0.c.f17369a.a(this.f13015m, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8835l = 1;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
        st.y(this.f13014l);
        qt.f9703d.a(this.f13013k, 1);
        int i2 = pt.f9191a;
        if (i2 == 7995848) {
            this.f8513a.f8832i = 1;
        }
        switch (i2) {
            case 7995848:
            case 10944967:
            case 11010503:
            case 11076039:
            case 11141575:
            case 11207111:
            case 16581063:
                if (st.o0("/sys/fytver/fyt_bin_version").contains("Ls18") || st.o0("/sys/fytver/fyt_bin_version").contains("Lt18")) {
                    if (g.f.n(11)) {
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
        int i4;
        int i5;
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 53) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, GLES10.GL_AMBIENT);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f13010h = b3 & 255;
                int i6 = 0;
                while (true) {
                    iArr = this.f13011i;
                    if (i6 < iArr.length) {
                        int i7 = this.f13010h;
                        if (i7 != iArr[i6][0]) {
                            i6++;
                        } else if (i7 != 0) {
                            this.f13009g = i6;
                        }
                    }
                }
                int i8 = this.f13010h;
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 6) {
                            if (i8 != 55) {
                                if (i8 != 224) {
                                    int i9 = b4 & 255;
                                    if (i9 != 1) {
                                        if (i9 == 0) {
                                            int i10 = this.f13009g;
                                            if (i10 < iArr.length) {
                                                i4 = 255;
                                                if (i10 != 255) {
                                                    l0.b0.l0(iArr[i10][1], 1);
                                                }
                                            } else {
                                                i4 = 255;
                                            }
                                            this.f13009g = i4;
                                        }
                                    } else if (i6 < iArr.length) {
                                        l0.b0.l0(iArr[i6][1], 0);
                                    }
                                    break;
                                } else if ((b4 & 255) == 1) {
                                    if (!o1.u.a0()) {
                                        st.z0(98, 1);
                                        SystemProperties.set("persist.lesc.video.ignore", "true");
                                        a.i.a0(250L);
                                        this.f13007e = true;
                                        o1.u.z();
                                        break;
                                    } else if (this.f13007e && o1.u.a0()) {
                                        st.z0(98, 0);
                                        a.i.a0(350L);
                                        SystemProperties.set("persist.lesc.video.ignore", "false");
                                        this.f13007e = false;
                                        break;
                                    }
                                }
                            } else if (pt.f9191a != 7995848) {
                                if ((b4 & 255) == 1) {
                                    l0.b0.l0(5, 0);
                                    l0.b0.l0(5, 1);
                                }
                                break;
                            } else {
                                int i11 = b4 & 255;
                                if (this.f13012j != i11) {
                                    this.f13012j = i11;
                                    if (i11 == 2) {
                                        if (!o1.u.S(a.b.Q)) {
                                            if (!o1.u.S(a.b.Q)) {
                                                o1.u.z();
                                            }
                                            break;
                                        } else if (this.f13004b == 0 && this.f13005c == 0) {
                                            l0.b0.l0(6, 0);
                                            l0.b0.l0(6, 1);
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (F == 1 && (b4 & 255) == 1) {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                            break;
                        }
                    } else if (F == 1 && (b4 & 255) == 1) {
                        l0.b0.l0(8, 0);
                        l0.b0.l0(8, 1);
                        break;
                    }
                } else if (F == 1 && (b4 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    break;
                }
                break;
            case 33:
                int i12 = bArr[i2 + 2] & 255;
                int i13 = bArr[i2 + 3] & 255;
                int i14 = bArr[i2 + 4] & 255;
                int i15 = i2 + 5;
                int i16 = bArr[i15] & 255;
                int i17 = bArr[i2 + 6] & 255;
                int i18 = bArr[i2 + 7] & 255;
                int i19 = bArr[i2 + 8] & 255;
                st.z0(10, (i12 >> 7) & 1);
                st.z0(11, (i12 >> 6) & 1);
                st.z0(12, (i12 >> 5) & 1);
                st.z0(13, (i12 >> 3) & 1);
                st.z0(62, (i12 >> 2) & 1);
                st.z0(15, (i12 >> 1) & 1);
                st.z0(16, (i12 >> 0) & 1);
                st.z0(18, (i13 >> 7) & 1);
                st.z0(19, (i13 >> 6) & 1);
                st.z0(20, (i13 >> 5) & 1);
                st.z0(21, i13 & 15);
                int i20 = (i17 >> 6) & 1;
                st.z0(37, i20);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i14 = bArr[i15] & 255;
                    i16 = bArr[i15] & 255;
                }
                if (i14 == 0) {
                    st.z0(27, -2);
                } else if (i14 == 127) {
                    st.z0(27, -3);
                } else if (i14 < 31 || i14 > 59) {
                    st.z0(27, -1);
                } else if (i20 == 1) {
                    st.z0(27, (i14 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(27, i14 * 5);
                }
                if (i16 == 0) {
                    st.z0(28, -2);
                } else if (i16 == 127) {
                    st.z0(28, -3);
                } else if (i16 < 31 || i16 > 59) {
                    st.z0(28, -1);
                } else if (i20 == 1) {
                    st.z0(28, (i16 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(28, i16 * 5);
                }
                st.z0(67, (i17 >> 0) & 1);
                st.z0(53, (i17 >> 2) & 1);
                st.z0(65, (i17 >> 3) & 1);
                if (i18 == 0) {
                    st.z0(40, -2);
                } else if (i18 == 127) {
                    st.z0(40, -3);
                } else if (i18 < 31 || i18 > 59) {
                    st.z0(40, -1);
                } else if (i20 == 1) {
                    st.z0(40, (i18 * 10) + i.a.Theme_findOnPagePreviousDrawable);
                } else {
                    st.z0(40, i18 * 5);
                }
                st.z0(42, (i19 >> 7) & 1);
                st.z0(43, (i19 >> 6) & 1);
                st.z0(46, (i19 >> 5) & 1);
                st.z0(47, (i19 >> 4) & 1);
                st.z0(67, (i19 >> 3) & 1);
                st.z0(44, 7 & i19);
                int i21 = i2 + 9;
                st.z0(29, (bArr[i21] >> 0) & 3);
                st.z0(30, (bArr[i21] >> 2) & 3);
                st.z0(31, (bArr[i21] >> 4) & 3);
                st.z0(32, (bArr[i21] >> 6) & 3);
                break;
            case 34:
                u0.d.R2(l0.c0.x1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.x1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.x1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.x1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                if (u0.b.f17342o == 0) {
                    if (l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) {
                        if (i23 != 0 || i25 != 0 || i27 != 0 || i29 != 0) {
                            u0.d.C2(1);
                        } else if (u0.b.f17345p == 1) {
                            l0.c0.f13061k = 2;
                            l0.b0.b(l0.c0.f13062l);
                        }
                    }
                    l0.c0.f13057g = i23;
                    l0.c0.f13058h = i25;
                    l0.c0.f13059i = i27;
                    l0.c0.f13060j = i29;
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i25;
                l0.c0.f13059i = i27;
                l0.c0.f13060j = i29;
                u0.d.D2(l0.c0.x1(bArr[i22] & 255));
                u0.d.E2(l0.c0.x1(bArr[i24] & 255));
                u0.d.F2(l0.c0.x1(bArr[i26] & 255));
                u0.d.G2(l0.c0.x1(bArr[i28] & 255));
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
                int i30 = i2 + 3;
                if (this.f13004b != ((bArr[i30] >> 0) & 1) || this.f13005c != ((bArr[i30] >> 4) & 1)) {
                    this.f13004b = (bArr[i30] >> 0) & 1;
                    int i31 = (bArr[i30] >> 4) & 1;
                    this.f13005c = i31;
                    if (u0.b.f17352r0 == 0) {
                        if (i31 == 1) {
                            y0.h.k(1);
                        } else {
                            y0.h.k(0);
                        }
                        int i32 = this.f13004b;
                        if (i32 == 1 || (i5 = this.f13005c) == 1) {
                            if (!o1.u.a0()) {
                                st.z0(98, 1);
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                this.f13007e = true;
                                o1.u.z();
                            }
                            u0.d.C2(0);
                            float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                            this.f13008f = y0.f.f18032c;
                            y0.h.t0((int) f2);
                        } else if (i32 == 0 && i5 == 0) {
                            y0.h.t0(this.f13008f);
                            if (this.f13007e && o1.u.a0()) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.f13007e = false;
                        }
                    }
                }
                if (E != 1) {
                    int i33 = i2 + 6;
                    l0.c0.a((bArr[i33] >> 2) & 1, (bArr[i33] >> 3) & 1, 0);
                } else if (pt.W != 0) {
                    int i34 = i2 + 6;
                    if (this.f13025w != ((bArr[i34] >> 3) & 1)) {
                        int i35 = (bArr[i34] >> 3) & 1;
                        this.f13025w = i35;
                        if (i35 != 1) {
                            if (this.f13007e && o1.u.a0()) {
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                st.z0(98, 0);
                            }
                            this.f13007e = false;
                        } else if (!o1.u.a0()) {
                            st.z0(98, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            this.f13007e = true;
                            o1.u.z();
                        }
                    }
                } else {
                    int i36 = i2 + 6;
                    if (this.f13025w != ((bArr[i36] >> 2) & 1)) {
                        int i37 = (bArr[i36] >> 2) & 1;
                        this.f13025w = i37;
                        if (i37 != 1) {
                            if (this.f13007e && o1.u.a0()) {
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                st.z0(98, 0);
                            }
                            this.f13007e = false;
                        } else if (!o1.u.a0()) {
                            st.z0(98, 1);
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            this.f13007e = true;
                            o1.u.z();
                        }
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f13016n.j();
        u0.c.f17381m.d(this.f13027y);
        l0.b0.p0(this.f13028z);
        u0.c.f17369a.d(this.f13015m);
        st.p0(this.f13014l);
        qt.f9703d.d(this.f13013k);
        switch (pt.f9191a) {
            case 7995848:
            case 10944967:
            case 11010503:
            case 11076039:
            case 11141575:
            case 11207111:
            case 16581063:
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
                break;
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 107) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            if (i2 == 1) {
                z.k.s(227, 167, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            }
            if (i2 != 2) {
                if (i2 != 45) {
                    return;
                }
                o3(iArr[0]);
                n3(iArr[1]);
                return;
            }
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            s3(iArr[0]);
            return;
        }
        int i3 = iArr[0] & 255;
        if (i3 == 181) {
            if (iArr[1] == 1 && !SystemProperties.getBoolean("persist.lesc.video.ignore", false) && F == 0) {
                y0.h.u0(I);
            }
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
        if (i3 == 247) {
            q3(iArr[1]);
            return;
        }
        switch (i3) {
            case 252:
                l3(iArr[1]);
                break;
            case i.a.Theme_dialogTitleDecorLayout /* 253 */:
                p3(iArr[1]);
                break;
            case 254:
                r3(iArr[1]);
                break;
            case 255:
                m3(iArr[1]);
                break;
            default:
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                break;
        }
    }

    public final void l3(int i2) {
        st.z0(106, i2);
        J = i2;
        int iB = this.f13016n.b(11, 36);
        int i3 = J;
        if (iB != i3) {
            this.f13016n.g(11, i3);
        }
    }

    public final void m3(int i2) {
        st.z0(99, i2);
        C = i2;
        z.k.s(227, 168, 5, i2, 0, 0, 0, 0);
        int iB = this.f13016n.b(2, 0);
        int i3 = C;
        if (iB != i3) {
            this.f13016n.g(2, i3);
        }
    }

    public final void n3(int i2) {
        st.z0(104, 65535 & i2);
        H = i2;
        if (this.f13016n.b(9, 0) != H) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(H)));
            this.f13016n.g(9, H);
        }
    }

    public final void o3(int i2) {
        st.z0(103, 65535 & i2);
        G = i2;
        if (this.f13016n.b(8, 0) != G) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(G)));
            this.f13016n.g(8, G);
        }
    }

    public final void p3(int i2) {
        st.z0(105, i2);
        I = i2;
        int iB = this.f13016n.b(10, 20);
        int i3 = I;
        if (iB != i3) {
            this.f13016n.g(10, i3);
        }
    }

    public final void q3(int i2) {
        st.z0(102, i2);
        F = i2;
        int iB = this.f13016n.b(15, 0);
        int i3 = F;
        if (iB != i3) {
            this.f13016n.g(15, i3);
        }
    }

    public final void r3(int i2) {
        st.z0(100, i2);
        D = i2;
        z.k.s(227, 198, 2, 182, i2);
        int iB = this.f13016n.b(7, 0);
        int i3 = D;
        if (iB != i3) {
            this.f13016n.g(7, i3);
        }
    }

    public final void s3(int i2) {
        E = i2;
        st.z0(101, i2);
        int iB = this.f13016n.b(1, 0);
        int i3 = E;
        if (iB != i3) {
            this.f13016n.g(1, i3);
        }
    }
}
