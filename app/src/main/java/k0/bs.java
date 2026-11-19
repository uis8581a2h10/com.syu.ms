package k0;

import android.os.SystemProperties;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class bs extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f3795s = 255;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f3796t = 20;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f3797u = 30;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f3798v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f3799w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3801c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3802d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 1}, new int[]{10, 26}, new int[]{11, 13}, new int[]{12, 6}, new int[]{13, 29}, new int[]{48, 38}, new int[]{49, 54}, new int[]{50, 9}, new int[]{51, 1}, new int[]{52, 24}, new int[]{53, 18}, new int[]{54, -1}, new int[]{55, 1}, new int[]{56, 67}, new int[]{57, 68}, new int[]{58, 6}, new int[]{61, 11}, new int[]{63, 0}, new int[]{64, 49}, new int[]{65, 40}, new int[]{66, 41}, new int[]{67, 42}, new int[]{68, 43}, new int[]{69, 44}, new int[]{70, 45}, new int[]{71, 46}, new int[]{72, 47}, new int[]{73, 48}, new int[]{74, 50}, new int[]{75, 51}, new int[]{129, -1}, new int[]{130, -1}, new int[]{131, -1}, new int[]{132, -1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3803e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3804f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3805g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3806h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3807i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f3808j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o1.g0 f3809k = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3810l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3811m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3812n = 13;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3813o = 23;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3814p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f3815q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f3816r = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = bs.f3795s;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && bs.f3795s == 13) {
                    y0.h.u0(bs.f3797u);
                }
                bs.f3795s = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(bs.this.f3816r);
            bs.this.f3814p = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bs bsVar = bs.this;
            int i2 = bsVar.f3814p - 1;
            bsVar.f3814p = i2;
            if (i2 <= 0) {
                l0.b0.p0(bsVar.f3816r);
                bs.this.f3814p = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 48, 0);
                bs bsVar2 = bs.this;
                bsVar2.h3(bsVar2.f3809k.b(23, 0));
                bs bsVar3 = bs.this;
                bsVar3.j3(bsVar3.f3809k.b(10, 20));
                bs bsVar4 = bs.this;
                bsVar4.g3(bsVar4.f3809k.b(11, 30));
                bs bsVar5 = bs.this;
                bsVar5.i3(bsVar5.f3809k.b(13, 0));
                if (o1.u.S(a.b.Q) || u0.b.D == 13) {
                    return;
                }
                y0.h.u0(bs.f3797u);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f3809k.a();
        u0.c.f17381m.a(this.f3815q, 1);
        u0.c.f17369a.a(this.f3808j, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
        otVar.f8835l = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == -88) {
            st.z0(99, bArr[i2 + 2] & 255);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 540);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f3801c = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f3802d;
                    if (i4 < iArr.length) {
                        int i5 = this.f3801c;
                        if (i5 != iArr[i4][0]) {
                            i4++;
                        } else if (i5 != 0) {
                            this.f3800b = i4;
                        }
                    }
                }
                int i6 = this.f3801c;
                if (i6 == 54) {
                    if ((b4 & 255) == 1) {
                        if (o1.u.a0()) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        } else {
                            o1.u.z();
                        }
                    }
                    break;
                } else if (i6 == 58) {
                    int i7 = this.f3807i;
                    if (i7 != b4) {
                        if (b4 == 2 && i7 == 1) {
                            if (!o1.u.S(a.b.Q)) {
                                o1.u.z();
                            } else if (this.f3803e == 0 && this.f3804f == 0) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        } else if (b4 == 0 && i7 == 1) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                        this.f3807i = b4;
                    }
                    break;
                } else if (i6 == 63) {
                    int i8 = this.f3807i;
                    if (i8 != b4) {
                        if (b4 == 2 && i8 == 1) {
                            if (u0.b.f17327j == 0) {
                                u0.d.N(1);
                            } else {
                                u0.d.N(0);
                            }
                        } else if (b4 == 0 && i8 == 1 && u0.b.f17327j == 0) {
                            u0.d.N(1);
                        }
                        this.f3807i = b4;
                    }
                    break;
                } else {
                    switch (i6) {
                        case 129:
                            for (int i9 = 0; i9 < (b4 & 255); i9++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        case 130:
                            for (int i10 = 0; i10 < (b4 & 255); i10++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case 131:
                            for (int i11 = 0; i11 < (b4 & 255); i11++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case 132:
                            for (int i12 = 0; i12 < (b4 & 255); i12++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        default:
                            int i13 = b4 & 255;
                            if (i13 == 1) {
                                if (i4 < iArr.length) {
                                    l0.b0.l0(iArr[i4][1], 0);
                                }
                            } else if (i13 == 0) {
                                int i14 = this.f3800b;
                                if (i14 < iArr.length && i14 != 255) {
                                    l0.b0.l0(iArr[i14][1], 1);
                                }
                                this.f3800b = 255;
                            }
                            break;
                    }
                }
                break;
            case 33:
                int i15 = bArr[i2 + 2] & 255;
                int i16 = bArr[i2 + 3] & 255;
                int i17 = i2 + 4;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 5;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 6;
                byte b5 = bArr[i21];
                st.z0(10, (i15 >> 7) & 1);
                st.z0(11, (i15 >> 6) & 1);
                st.z0(12, (i15 >> 5) & 1);
                st.z0(13, (i15 >> 3) & 1);
                st.z0(14, (i15 >> 2) & 1);
                st.z0(16, (i15 >> 0) & 1);
                st.z0(15, (i15 >> 1) & 1);
                st.z0(18, (i16 >> 7) & 1);
                st.z0(19, (i16 >> 6) & 1);
                st.z0(20, (i16 >> 5) & 1);
                st.z0(21, bArr[i2 + 7] & 255);
                st.z0(37, (bArr[i21] >> 6) & 1);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i18 = bArr[i19] & 255;
                    i20 = bArr[i17] & 255;
                }
                if (i18 == 0) {
                    st.z0(27, -2);
                } else if (i18 == 31) {
                    st.z0(27, -3);
                } else if (i18 < 0 || i18 > 28) {
                    st.z0(27, -1);
                } else if (((bArr[i21] >> 6) & 1) == 1) {
                    st.z0(27, (i18 * 10) + 590);
                } else {
                    st.z0(27, (i18 * 5) + 155);
                }
                if (i20 == 0) {
                    st.z0(28, -2);
                } else if (i20 == 31) {
                    st.z0(28, -3);
                } else if (i20 < 1 || i20 > 28) {
                    st.z0(28, -1);
                } else if (((bArr[i21] >> 6) & 1) == 1) {
                    st.z0(28, (i20 * 10) + 590);
                } else {
                    st.z0(28, (i20 * 5) + 155);
                }
                st.z0(67, (bArr[i21] >> 0) & 1);
                st.z0(66, (bArr[i21] >> 1) & 1);
                st.z0(53, (bArr[i21] >> 2) & 1);
                st.z0(65, (bArr[i21] >> 3) & 1);
                int i22 = i2 + 9;
                st.z0(29, (bArr[i22] >> 0) & 3);
                st.z0(30, (bArr[i22] >> 2) & 3);
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2]));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3]));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4]));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5]));
                break;
            case 35:
                int i23 = i2 + 2;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 3;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 4;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 5;
                int i30 = 255 & bArr[i29];
                if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i24;
                l0.c0.f13058h = i26;
                l0.c0.f13059i = i28;
                l0.c0.f13060j = i30;
                u0.d.D2(l0.c0.E0(bArr[i23]));
                u0.d.E2(l0.c0.E0(bArr[i25]));
                u0.d.F2(l0.c0.E0(bArr[i27]));
                u0.d.G2(l0.c0.E0(bArr[i29]));
                break;
            case 36:
                int i31 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (i31 >> 7) & 1);
                    st.z0(2, (i31 >> 6) & 1);
                } else {
                    st.z0(1, (i31 >> 6) & 1);
                    st.z0(2, (i31 >> 7) & 1);
                }
                st.z0(3, (i31 >> 4) & 1);
                st.z0(4, (i31 >> 5) & 1);
                st.z0(5, (i31 >> 3) & 1);
                st.z0(0, (i31 >> 2) & 1);
                int i32 = i2 + 3;
                if (this.f3803e != ((bArr[i32] >> 0) & 1) || this.f3804f != ((bArr[i32] >> 4) & 1)) {
                    int i33 = (bArr[i32] >> 0) & 1;
                    this.f3803e = i33;
                    int i34 = (bArr[i32] >> 4) & 1;
                    this.f3804f = i34;
                    if (u0.b.f17352r0 == 0) {
                        if (i33 == 1 || i34 == 1) {
                            if (!o1.u.a0()) {
                                st.z0(98, 1);
                                this.f3805g = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f3806h = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i33 == 0 && i34 == 0) {
                            n1.b bVarP = a.f.p();
                            LogType logType = LogType.CANBUS;
                            bVarP.t(logType, "Jumppage out 111  = " + this.f3805g + "----JumpPage.isCarUiTop() = " + o1.u.a0());
                            if (this.f3805g && o1.u.a0()) {
                                st.z0(98, 0);
                                y0.h.t0(this.f3806h);
                                a.i.a0(100L);
                                a.f.p().t(logType, "Jumppage out 22222  = " + this.f3805g + "----JumpPage.isCarUiTop() = " + o1.u.a0());
                                o1.u.k();
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            a.f.p().t(logType, "Jumppage out 333333  = " + this.f3805g + "----JumpPage.isCarUiTop() = " + o1.u.a0());
                            this.f3805g = false;
                        }
                    }
                }
                int i35 = i2 + 6;
                l0.c0.a((bArr[i35] >> 2) & 1, (bArr[i35] >> 3) & 1, 0);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f3809k.j();
        u0.c.f17381m.d(this.f3815q);
        l0.b0.p0(this.f3816r);
        u0.c.f17369a.d(this.f3808j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 104) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            if (i2 == 1) {
                if (iArr == null || iArr.length <= 0) {
                    return;
                }
                z.k.s(227, 168, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                return;
            }
            if (i2 != 6) {
                return;
            }
            if (iArr[0] == 0 && !SystemProperties.getBoolean("persist.lesc.video.ignore", false)) {
                y0.h.u0(f3796t);
            }
            if (pt.U == 1) {
                o1.x.x(pt.f9201f, 1001, iArr[0]);
                return;
            }
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if ((iArr[0] & 255) == 253) {
            j3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 252) {
            g3(iArr[1]);
            return;
        }
        if ((iArr[0] & 255) == 249) {
            i3(iArr[1]);
        } else if ((iArr[0] & 255) == 244) {
            h3(iArr[1]);
        } else {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
    }

    public final void g3(int i2) {
        st.z0(101, i2);
        f3797u = i2;
        int iB = this.f3809k.b(11, 30);
        int i3 = f3797u;
        if (iB != i3) {
            this.f3809k.g(11, i3);
        }
    }

    public final void h3(int i2) {
        st.z0(102, i2);
        f3799w = i2;
        if (this.f3809k.b(23, 0) != f3799w) {
            SystemProperties.set("persist.sys.allscreenon", String.format(Locale.US, "%d", Integer.valueOf(f3799w)));
            this.f3809k.g(23, f3799w);
        }
    }

    public final void i3(int i2) {
        st.z0(103, i2);
        f3798v = i2;
        z.k.s(227, 198, 2, 177, i2);
        int iB = this.f3809k.b(13, 0);
        int i3 = f3798v;
        if (iB != i3) {
            this.f3809k.g(13, i3);
        }
    }

    public final void j3(int i2) {
        st.z0(100, i2);
        f3796t = i2;
        int iB = this.f3809k.b(10, 20);
        int i3 = f3796t;
        if (iB != i3) {
            this.f3809k.g(10, i3);
        }
    }
}
