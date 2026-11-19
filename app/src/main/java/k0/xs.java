package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class xs extends nt {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f12308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f12309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f12310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f12311w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12316f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12312b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12313c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12314d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12315e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12317g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f12318h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{17, 1}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 12}, new int[]{24, 13}, new int[]{25, 1}, new int[]{32, 34}, new int[]{33, 35}, new int[]{34, 32}, new int[]{35, 33}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12319i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12320j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12321k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12322l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o1.g0 f12323m = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12324n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12325o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12326p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12327q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f12328r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f12329s = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xs xsVar = xs.this;
            int i2 = y0.f.Q0;
            xsVar.f12325o = i2;
            z.k.s(227, 161, 1, (xsVar.f12324n & 1) | ((i2 << 3) & 8));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(xs.this.f12329s);
            xs.this.f12327q = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xs xsVar = xs.this;
            int i2 = xsVar.f12327q - 1;
            xsVar.f12327q = i2;
            if (i2 <= 0) {
                l0.b0.p0(xsVar.f12329s);
                xs.this.f12327q = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                xs xsVar2 = xs.this;
                xsVar2.d3(xsVar2.f12323m.b(1, 0) & 255, (xs.this.f12323m.b(1, 0) >> 8) & 255, xs.this.f12323m.b(2, 0) & 255, (xs.this.f12323m.b(2, 0) >> 8) & 255);
                xs xsVar3 = xs.this;
                xsVar3.e3(xsVar3.f12323m.b(3, 0), xs.this.f12323m.b(4, 0));
                switch (pt.f9191a) {
                    case 1769928:
                    case 1835464:
                        z.k.s(227, 226, 1, 1);
                        break;
                    case 1901000:
                        z.k.s(227, 226, 1, 2);
                        break;
                    case 1966536:
                        z.k.s(227, 226, 1, 3);
                        break;
                    case 2032072:
                        z.k.s(227, 226, 1, 4);
                        break;
                    case 2097608:
                        z.k.s(227, 226, 1, 5);
                        break;
                    case 2163144:
                        z.k.s(227, 226, 1, 16);
                        break;
                    case 2228680:
                        z.k.s(227, 226, 1, 17);
                        break;
                    case 2294216:
                        z.k.s(227, 226, 1, 18);
                        break;
                    case 2359752:
                        z.k.s(227, 226, 1, 32);
                        break;
                    case 2425288:
                        z.k.s(227, 226, 1, 33);
                        break;
                    case 2490824:
                        z.k.s(227, 226, 1, 34);
                        break;
                    case 2556360:
                        z.k.s(227, 226, 1, 48);
                        break;
                    case 2621896:
                        z.k.s(227, 226, 1, 49);
                        break;
                    case 2687432:
                        z.k.s(227, 226, 1, 50);
                        break;
                    case 2752968:
                        z.k.s(227, 226, 1, 51);
                        break;
                    case 2818504:
                        z.k.s(227, 226, 1, 52);
                        break;
                    case 2884040:
                        z.k.s(227, 226, 1, 53);
                        break;
                    case 2949576:
                        z.k.s(227, 226, 1, 64);
                        break;
                    case 3015112:
                        z.k.s(227, 226, 1, 65);
                        break;
                    case 3080648:
                        z.k.s(227, 226, 1, 66);
                        break;
                    case 3146184:
                        z.k.s(227, 226, 1, 80);
                        break;
                    case 3211720:
                        z.k.s(227, 226, 1, 81);
                        break;
                    case 3277256:
                        z.k.s(227, 226, 1, 82);
                        break;
                    case 3342792:
                        z.k.s(227, 226, 1, 112);
                        break;
                    case 3408328:
                        z.k.s(227, 226, 1, 113);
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
        this.f12323m.a();
        u0.c.f17381m.a(this.f12328r, 1);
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
        y0.g.f18105t.a(this.f12326p, 1);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0369  */
    /* JADX WARN: Code duplicated, block: B:105:0x0372  */
    /* JADX WARN: Code duplicated, block: B:106:0x037b  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:110:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0355 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0357  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2 = bArr[i2];
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, 540);
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            st.z0(99, bArr[i2 + 2] & 255);
            st.z0(100, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(101, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(102, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(103, (255 & bArr[i2 + 9]) | ((bArr[i2 + 10] << 8) & 65280));
            int i9 = i2 + 11;
            st.z0(104, (bArr[i9] >> 4) & 15);
            st.z0(105, (bArr[i9] >> 3) & 1);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f12317g = b3 & 255;
                int i10 = 0;
                while (true) {
                    iArr = this.f12318h;
                    if (i10 < iArr.length) {
                        int i11 = this.f12317g;
                        if (i11 != iArr[i10][0]) {
                            i10++;
                        } else if (i11 != 0) {
                            this.f12316f = i10;
                        }
                    }
                }
                if (this.f12317g != 10) {
                    int i12 = b4 & 255;
                    if (i12 != 1) {
                        if (i12 == 0) {
                            int i13 = this.f12316f;
                            if (i13 < iArr.length && i13 != 255) {
                                l0.b0.l0(iArr[i13][1], 1);
                            }
                            this.f12316f = 255;
                        }
                    } else if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                    }
                } else if ((b4 & 255) == 1) {
                    int i14 = h0.c.E;
                    if (i14 == 3 || i14 == 4 || i14 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else if (!u0.i.l3().r3()) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    } else {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                }
                break;
            case 33:
                int i15 = i2 + 2;
                st.z0(10, (bArr[i15] >> 7) & 1);
                st.z0(11, (bArr[i15] >> 6) & 1);
                st.z0(12, (bArr[i15] >> 5) & 1);
                st.z0(16, (bArr[i15] >> 4) & 1);
                st.z0(13, (bArr[i15] >> 3) & 1);
                st.z0(62, (bArr[i15] >> 2) & 1);
                st.z0(65, (bArr[i15] >> 1) & 1);
                st.z0(15, (bArr[i15] >> 0) & 1);
                int i16 = i2 + 3;
                st.z0(18, (bArr[i16] >> 7) & 1);
                st.z0(19, (bArr[i16] >> 6) & 1);
                st.z0(20, (bArr[i16] >> 5) & 1);
                st.z0(53, (bArr[i16] >> 4) & 1);
                st.z0(21, 15 & (bArr[i16] >> 0));
                int i17 = i2 + 4;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 5;
                int i20 = bArr[i19] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i18 = bArr[i19] & 255;
                    i20 = bArr[i17] & 255;
                }
                if (i18 == 0) {
                    st.z0(27, -2);
                } else if (i18 == 127) {
                    st.z0(27, -3);
                } else if (i18 < 74 || i18 > 106) {
                    st.z0(27, i18 * 5);
                } else {
                    st.z0(27, (i18 - 16) * 10);
                }
                if (i20 == 0) {
                    st.z0(28, -2);
                } else if (i20 == 127) {
                    st.z0(28, -3);
                } else if (i20 < 74 || i20 > 106) {
                    st.z0(28, i20 * 5);
                } else {
                    st.z0(28, (i20 - 16) * 10);
                }
                int i21 = i2 + 6;
                st.z0(42, (bArr[i21] >> 7) & 1);
                st.z0(43, (bArr[i21] >> 6) & 1);
                st.z0(44, (bArr[i21] >> 3) & 7);
                if (((bArr[i21] >> 2) & 1) != 1) {
                    if (((bArr[i21] >> 1) & 1) == 1) {
                        i4 = 1;
                        i5 = 0;
                    } else if (((bArr[i21] >> 0) & 1) == 1) {
                        i5 = 1;
                        i4 = 0;
                    } else {
                        i4 = 0;
                    }
                    st.z0(46, i4);
                    st.z0(47, i5);
                    i6 = bArr[i2 + 8] & 255;
                    if (i6 != 0) {
                        st.z0(40, -2);
                    } else if (i6 != 127) {
                        st.z0(40, -3);
                    } else if (i6 >= 74 || i6 > 106) {
                        st.z0(40, i6 * 5);
                    } else {
                        st.z0(40, (i6 - 16) * 10);
                    }
                    int i22 = i2 + 9;
                    st.z0(29, (bArr[i22] >> 2) & 3);
                    st.z0(30, (bArr[i22] >> 0) & 3);
                    int i23 = i2 + 10;
                    st.z0(31, (bArr[i23] >> 2) & 3);
                    st.z0(32, (bArr[i23] >> 0) & 3);
                    i7 = i2 + 11;
                    if (((bArr[i7] >> 1) & 3) == 2) {
                        st.z0(37, 1);
                    } else {
                        st.z0(37, 0);
                    }
                    st.z0(67, (bArr[i7] >> 0) & 1);
                    i8 = bArr[i2 + 7] & 255;
                    if (i8 == 255 && i8 != 0) {
                        u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((i8 * 18) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i8 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    } else {
                        u0.d.B3(0);
                    }
                } else {
                    i4 = 1;
                }
                i5 = i4;
                st.z0(46, i4);
                st.z0(47, i5);
                i6 = bArr[i2 + 8] & 255;
                if (i6 != 0) {
                    st.z0(40, -2);
                } else if (i6 != 127) {
                    st.z0(40, -3);
                } else if (i6 >= 74) {
                    st.z0(40, i6 * 5);
                } else {
                    st.z0(40, i6 * 5);
                }
                int i24 = i2 + 9;
                st.z0(29, (bArr[i24] >> 2) & 3);
                st.z0(30, (bArr[i24] >> 0) & 3);
                int i25 = i2 + 10;
                st.z0(31, (bArr[i25] >> 2) & 3);
                st.z0(32, (bArr[i25] >> 0) & 3);
                i7 = i2 + 11;
                if (((bArr[i7] >> 1) & 3) == 2) {
                    st.z0(37, 1);
                } else {
                    st.z0(37, 0);
                }
                st.z0(67, (bArr[i7] >> 0) & 1);
                i8 = bArr[i2 + 7] & 255;
                if (i8 == 255) {
                }
                u0.d.B3(0);
                break;
            case 34:
                u0.d.R2(l0.c0.K0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.K0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i26 = i2 + 2;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 3;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 4;
                int i31 = bArr[i30] & 255;
                int i32 = i2 + 5;
                int i33 = bArr[i32] & 255;
                if (i27 == 0 && i29 == 0 && i31 == 0 && i33 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i27 || l0.c0.f13058h != i29 || l0.c0.f13059i != i31 || l0.c0.f13060j != i33) && this.f12312b == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 5;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i27;
                l0.c0.f13058h = i29;
                l0.c0.f13059i = i31;
                l0.c0.f13060j = i33;
                u0.d.D2(l0.c0.K0(bArr[i26] & 255));
                u0.d.E2(l0.c0.K0(bArr[i28] & 255));
                u0.d.F2(l0.c0.K0(bArr[i30] & 255));
                u0.d.G2(l0.c0.K0(bArr[i32] & 255));
                break;
            case 36:
                int i34 = i2 + 2;
                byte b5 = bArr[i34];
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
                if (this.f12312b != ((bArr[i34] >> 0) & 3) || this.f12313c != ((bArr[i2 + 3] >> 0) & 1)) {
                    int i35 = (bArr[i34] >> 0) & 3;
                    this.f12312b = i35;
                    int i36 = (bArr[i2 + 3] >> 0) & 1;
                    this.f12313c = i36;
                    if (u0.b.f17352r0 == 0) {
                        if (i35 == 1 || i36 == 1) {
                            if (!o1.u.a0()) {
                                st.z0(98, 1);
                                this.f12315e = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f12314d = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i35 == 0 && i36 == 0) {
                            if (this.f12315e && o1.u.a0()) {
                                y0.h.t0(this.f12314d);
                                st.z0(98, 0);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                            }
                            this.f12315e = false;
                        }
                    }
                }
                int i37 = i2 + 3;
                l0.c0.a((bArr[i37] >> 1) & 1, (bArr[i37] >> 0) & 1, (bArr[i37] >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12323m.j();
        u0.c.f17381m.d(this.f12328r);
        l0.b0.p0(this.f12329s);
        y0.g.f18105t.d(this.f12326p);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 110) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                z.k.s(227, 232, 2, iArr[0], iArr[1]);
                break;
            case 1:
                int i3 = iArr[0];
                this.f12324n = i3;
                z.k.s(227, 161, 1, (i3 & 1) | (8 & (this.f12325o << 3)));
                break;
            case 2:
                z.k.s(227, 175, 1, iArr[0]);
                break;
            case 3:
                z.k.s(227, 162, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                break;
            case 4:
                d3(iArr[0], iArr[1], iArr[2], iArr[3]);
                break;
            case 5:
                e3(iArr[0], iArr[1]);
                break;
            case 6:
                if (pt.U == 1) {
                    o1.x.x(pt.f9201f, 1001, iArr[0]);
                }
                break;
        }
    }

    public final void d3(int i2, int i3, int i4, int i5) {
        int i6 = ((i3 << 8) & 65280) | (i2 & 255);
        st.z0(106, i6);
        int i7 = (65280 & (i5 << 8)) | (i4 & 255);
        st.z0(107, i7);
        f12308t = i6;
        f12309u = i7;
        z.k.s(227, 163, 4, i2, i3, i4, i5);
        int iB = this.f12323m.b(1, 0);
        int i8 = f12308t;
        if (iB != i8) {
            this.f12323m.g(1, i8);
        }
        int iB2 = this.f12323m.b(2, 0);
        int i9 = f12309u;
        if (iB2 != i9) {
            this.f12323m.g(2, i9);
        }
    }

    public final void e3(int i2, int i3) {
        st.z0(108, i2);
        st.z0(109, i3);
        f12310v = i2;
        f12311w = i3;
        z.k.s(227, 164, 2, i2, i3);
        int iB = this.f12323m.b(3, 0);
        int i4 = f12310v;
        if (iB != i4) {
            this.f12323m.g(3, i4);
        }
        int iB2 = this.f12323m.b(4, 0);
        int i5 = f12311w;
        if (iB2 != i5) {
            this.f12323m.g(4, i5);
        }
    }
}
