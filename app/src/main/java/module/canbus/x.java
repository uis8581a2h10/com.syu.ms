package module.canbus;

import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.util.DisplayMetrics;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class x extends nt {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f14954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f14955n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14956o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14957p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14958q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f14959r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f14960s = {0, 1, 3, 7, 10, 13, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f14961t = {0, 1, 3, 4, 5, 7, 8, 9, 11, 13, 14, 15, 16, 17, 18, 20, 22};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o1.f<f> f14962u = new o1.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14964c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14965d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{33, 0}, new int[]{34, 5}, new int[]{35, 6}, new int[]{36, 1}, new int[]{37, 7}, new int[]{38, 8}, new int[]{39, 24}, new int[]{40, 54}, new int[]{41, 30}, new int[]{42, 31}, new int[]{43, 7}, new int[]{44, 7}, new int[]{45, 30}, new int[]{46, 31}, new int[]{47, 5}, new int[]{48, 18}, new int[]{49, 54}, new int[]{50, 2}, new int[]{51, 16}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14966e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14967f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14968g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f14969h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f14970i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14971j = 100;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f14972k = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14973l = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 2, 41, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(x.this.f14969h);
            x.this.f14967f = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x xVar = x.this;
            int i2 = xVar.f14967f - 1;
            xVar.f14967f = i2;
            if (i2 <= 0) {
                l0.b0.p0(xVar.f14969h);
                x.this.f14967f = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (pt.f9195c != 2) {
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 48, 0);
                }
            } else {
                if (u0.b.f17301a0 != 1) {
                    z.k.s(227, 132, 2, 9, 0);
                    return;
                }
                z.k.s(227, 132, 2, 9, 1);
                z.k.s(227, 144, 2, 23, 0);
                z.k.s(227, 144, 2, 48, 0);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.r3();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                if (x.this.f14971j > 100) {
                    x.f3(x.this);
                    if (x.this.f14973l == x.this.f14971j / 100) {
                        x.this.f14973l = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = x.f14955n = x.f14960s[0];
                } else {
                    int unused2 = x.f14955n = x.f14960s[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (x.this.f8513a.f8826c == 1) {
                    if (x.f14956o != x.f14958q) {
                        x.this.q3();
                    }
                    if (x.f14957p != x.f14959r) {
                        x.this.p3();
                    }
                }
            }
        }
    }

    public static class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14981c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14982d;

        public f(int i2, int i3) {
            this.f14979a = i2;
            this.f14982d = i3;
        }

        public synchronized void a(int i2) {
            this.f14980b = i2;
            if (!this.f14981c) {
                this.f14981c = true;
                o1.k.a().postDelayed(this, this.f14982d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 132, 2, this.f14979a, this.f14980b);
            this.f14981c = false;
        }
    }

    public static /* synthetic */ int f3(x xVar) {
        int i2 = xVar.f14973l;
        xVar.f14973l = i2 + 1;
        return i2;
    }

    public static void n3(int i2, int i3) {
        f fVarC = f14962u.c(i2);
        if (fVarC != null) {
            fVarC.a(i3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (pt.f9195c == 2) {
            y0.f.C0 = 7;
        }
        y0.f.C0 = 18;
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f14961t;
            f14958q = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14959r = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        otVar.f8827d = 0;
        st.y(this.f14966e);
        u0.c.f17381m.a(this.f14968g, 1);
        if (pt.f9195c != 2) {
            ot otVar2 = this.f8513a;
            otVar2.f8825b = 0;
            otVar2.f8826c = 0;
        } else {
            ot otVar3 = this.f8513a;
            otVar3.f8825b = 1;
            otVar3.f8826c = 0;
            init();
            o3();
            y0.g.f18089d.a(this.f14970i, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2;
        int[][] iArr;
        int i4;
        int i5;
        byte b3 = bArr[i2];
        if (b3 == -53) {
            st.z0(98, bArr[i2 + 2] & 255);
        }
        if (b3 == 23) {
            if (pt.a()) {
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                byte b6 = bArr[i2 + 5];
                byte b7 = bArr[i2 + 6];
                byte b8 = bArr[i2 + 7];
                byte b9 = bArr[i2 + 9];
                b2 = 255;
                f14956o = o0.a(b4 & 255, 0, 22);
                f14957p = o0.a(b5 & 255, 0, 22);
                f14954m = o0.a(b9 & 255, 0, 45);
            } else {
                b2 = 255;
            }
            st.z0(125, bArr[i2 + 2] & b2);
            st.z0(126, bArr[i2 + 3] & b2);
            st.z0(127, bArr[i2 + 4] & b2);
            st.z0(128, bArr[i2 + 5] & b2);
            st.z0(129, bArr[i2 + 6] & b2);
            st.z0(130, bArr[i2 + 7] & b2);
            st.z0(131, bArr[i2 + 8] & b2);
            st.z0(132, bArr[i2 + 9] & b2);
            st.z0(133, bArr[i2 + 10] & b2);
            st.z0(134, bArr[i2 + 11] & b2);
            st.z0(135, bArr[i2 + 12] & b2);
            st.z0(136, bArr[i2 + 13] & b2);
            st.z0(137, bArr[i2 + 14] & b2);
            return;
        }
        if (b3 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 64) {
            int i6 = i2 + 2;
            st.z0(99, (bArr[i6] >> 5) & 7);
            st.z0(100, (bArr[i6] >> 2) & 3);
            int i7 = i2 + 3;
            st.z0(101, (bArr[i7] >> 6) & 3);
            st.z0(102, (bArr[i7] >> 5) & 1);
            st.z0(103, (bArr[i7] >> 4) & 1);
            st.z0(104, (bArr[i7] >> 2) & 3);
            st.z0(105, (bArr[i7] >> 1) & 1);
            int i8 = i2 + 4;
            st.z0(106, (bArr[i8] >> 7) & 1);
            st.z0(107, (bArr[i8] >> 4) & 7);
            st.z0(108, (bArr[i8] >> 1) & 7);
            int i9 = i2 + 5;
            st.z0(109, (bArr[i9] >> 6) & 3);
            st.z0(110, (bArr[i9] >> 4) & 3);
            st.z0(111, (bArr[i9] >> 0) & 7);
            int i10 = i2 + 6;
            st.z0(112, (bArr[i10] >> 7) & 1);
            st.z0(113, (bArr[i10] >> 6) & 1);
            st.z0(114, (bArr[i10] >> 5) & 1);
            st.z0(115, (bArr[i10] >> 3) & 3);
            st.z0(116, (bArr[i10] >> 2) & 1);
            st.z0(117, (bArr[i10] >> 0) & 3);
            int i11 = i2 + 7;
            st.z0(118, (bArr[i11] >> 7) & 1);
            st.z0(119, (bArr[i11] >> 6) & 1);
            st.z0(120, (bArr[i11] >> 4) & 3);
            st.z0(121, (bArr[i11] >> 2) & 3);
            st.z0(122, (bArr[i11] >> 1) & 1);
            int i12 = i2 + 8;
            st.z0(123, (bArr[i12] >> 6) & 3);
            st.z0(124, (bArr[i12] >> 4) & 3);
            return;
        }
        if (b3 == 40) {
            int i13 = bArr[i2 + 2] & 255;
            int i14 = bArr[i2 + 3] & 255;
            int i15 = i2 + 4;
            int i16 = bArr[i15] & 255;
            int i17 = i2 + 5;
            int i18 = bArr[i17] & 255;
            int i19 = bArr[i2 + 6] & 255;
            st.z0(10, (i13 >> 7) & 1);
            st.z0(11, (i13 >> 6) & 1);
            st.z0(12, (i13 >> 5) & 1);
            st.z0(13, (i13 >> 3) & 1);
            st.z0(14, (i13 >> 2) & 1);
            st.z0(65, (i13 >> 1) & 1);
            st.z0(18, (i14 >> 7) & 1);
            st.z0(19, (i14 >> 6) & 1);
            st.z0(20, (i14 >> 5) & 1);
            st.z0(21, (i14 >> 0) & 15);
            st.z0(16, (i19 >> 6) & 1);
            st.z0(67, (i19 >> 2) & 1);
            int i20 = (i19 >> 0) & 1;
            st.z0(37, i20);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i16 = bArr[i17] & 255;
                i18 = bArr[i15] & 255;
            }
            if (i16 == 0) {
                st.z0(27, -2);
            } else if (i16 == 31) {
                st.z0(27, -3);
            } else if (i20 == 0) {
                if (i16 >= 1 && i16 <= 29) {
                    st.z0(27, (i16 * 5) + 175);
                } else if (i16 < 33 || i16 > 38) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, ((i16 - 33) * 5) + 150);
                }
            } else if (i16 >= 1 && i16 <= 29) {
                st.z0(27, (i16 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (i16 < 33 || i16 > 38) {
                st.z0(27, -1);
            } else {
                st.z0(27, ((i16 - 33) * 10) + 590);
            }
            if (i18 == 0) {
                st.z0(28, -2);
            } else if (i18 == 31) {
                st.z0(28, -3);
            } else if (i20 == 0) {
                if (i18 >= 1 && i18 <= 29) {
                    st.z0(28, (i18 * 5) + 175);
                } else if (i18 < 33 || i18 > 38) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, ((i18 - 33) * 5) + 150);
                }
            } else if (i18 >= 1 && i18 <= 29) {
                st.z0(28, (i18 * 10) + DisplayMetrics.DENSITY_XXXHIGH);
            } else if (i18 < 33 || i18 > 38) {
                st.z0(28, -1);
            } else {
                st.z0(28, ((i18 - 33) * 10) + 590);
            }
            int i21 = bArr[i2 + 7] & 255;
            if (i21 == 255 || i21 == 0) {
                u0.d.A3(0);
                return;
            } else {
                u0.d.A3((i21 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                return;
            }
        }
        if (b3 == 41) {
            if (pt.f9195c == 3) {
                st.o(bArr[i2 + 2], false, 100);
                return;
            } else {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 1340);
                return;
            }
        }
        switch (b3) {
            case 32:
                if (pt.a()) {
                    byte b10 = bArr[i2 + 2];
                    byte b11 = bArr[i2 + 3];
                    this.f14964c = b10 & 255;
                    int i22 = 0;
                    while (true) {
                        iArr = this.f14965d;
                        if (i22 < iArr.length) {
                            int i23 = this.f14964c;
                            if (i23 != iArr[i22][0]) {
                                i22++;
                            } else if (i23 != 0) {
                                this.f14963b = i22;
                            }
                        }
                    }
                    switch (this.f14964c) {
                        case 41:
                        case 45:
                            for (int i24 = 0; i24 < (b11 & 255); i24++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case 42:
                        case 46:
                            for (int i25 = 0; i25 < (b11 & 255); i25++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        case 43:
                            for (int i26 = 0; i26 < (b11 & 255); i26++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case 44:
                            for (int i27 = 0; i27 < (b11 & 255); i27++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        default:
                            int i28 = b11 & 255;
                            if (i28 == 1) {
                                if (i22 < iArr.length) {
                                    l0.b0.l0(iArr[i22][1], 0);
                                }
                            } else if (i28 == 0) {
                                int i29 = this.f14963b;
                                if (i29 < iArr.length) {
                                    i4 = 255;
                                    if (i29 != 255) {
                                        l0.b0.l0(iArr[i29][1], 1);
                                    }
                                } else {
                                    i4 = 255;
                                }
                                this.f14963b = i4;
                            }
                            break;
                    }
                }
                break;
            case 33:
                int i30 = bArr[i2 + 2] & 255;
                int i31 = bArr[i2 + 3] & 255;
                int i32 = i2 + 4;
                int i33 = bArr[i32] & 255;
                int i34 = i2 + 5;
                int i35 = bArr[i34] & 255;
                int i36 = bArr[i2 + 6] & 255;
                st.z0(10, (i30 >> 7) & 1);
                st.z0(11, (i30 >> 6) & 1);
                st.z0(12, (i30 >> 5) & 1);
                st.z0(13, (i30 >> 3) & 1);
                st.z0(14, (i30 >> 2) & 1);
                st.z0(18, (i31 >> 7) & 1);
                st.z0(19, (i31 >> 6) & 1);
                st.z0(20, (i31 >> 5) & 1);
                st.z0(16, (i36 >> 6) & 1);
                st.z0(21, (i31 >> 0) & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i5 = 255;
                    i33 = bArr[i34] & 255;
                    i35 = bArr[i32] & 255;
                } else {
                    i5 = 255;
                }
                if (((i36 >> 1) & 1) == 0) {
                    if (i33 == 0) {
                        st.z0(27, -2);
                    } else if (i33 != i5) {
                        st.z0(27, i33);
                    } else {
                        st.z0(27, -3);
                    }
                    if (i35 == 0) {
                        st.z0(28, -2);
                    } else if (i35 != 255) {
                        st.z0(28, i35);
                    } else {
                        st.z0(28, -3);
                    }
                } else {
                    st.z0(27, -1);
                    st.z0(28, -1);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.b1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.b1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.b1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.b1(bArr[i2 + 5] & 255));
                break;
            case 35:
                u0.d.D2(l0.c0.b1(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.b1(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.b1(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.b1(bArr[i2 + 5] & 255));
                break;
            case 36:
                byte b12 = bArr[i2 + 2];
                if (((b12 >> 0) & 1) == 1) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b12 >> 7) & 1);
                        st.z0(2, (b12 >> 6) & 1);
                    } else {
                        st.z0(1, (b12 >> 6) & 1);
                        st.z0(2, (b12 >> 7) & 1);
                    }
                    st.z0(3, (b12 >> 4) & 1);
                    st.z0(4, (b12 >> 5) & 1);
                    st.z0(5, (b12 >> 3) & 1);
                    st.z0(0, (b12 >> 2) & 1);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f14968g);
        l0.b0.p0(this.f14969h);
        y0.g.f18089d.d(this.f14970i);
        l0.b0.o0(this.f14972k);
        st.p0(this.f14966e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 139) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 202, 2, iArr[0], 0);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        } else if (i2 == 2) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14955n = f14960s[o0.a(i2, 0, 36)];
        }
    }

    public final void init() {
        o1.f<f> fVar = f14962u;
        fVar.f(1, new f(1, 100));
        fVar.f(2, new f(2, 100));
        fVar.f(8, new f(8, 100));
    }

    public final void o3() {
        Z2(y0.f.f18032c);
        R2(null);
    }

    public final synchronized void p3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        n3(2, f14959r);
    }

    public final synchronized void q3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        n3(1, f14958q);
    }

    public final synchronized void r3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        n3(8, f14960s[o0.a(y0.f.f18032c, 0, 36)]);
    }
}
