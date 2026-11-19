package k0;

import android.content.pm.PackageManager;
import android.os.SystemProperties;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class nk extends nt {
    public static int A = 0;
    public static int B = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f8374w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f8375x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f8376y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f8377z = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8379c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8380d = {new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 8}, new int[]{5, 7}, new int[]{6, 12}, new int[]{9, 2}, new int[]{16, 1}, new int[]{17, 13}, new int[]{18, 18}, new int[]{19, 24}, new int[]{20, 54}, new int[]{21, -1}, new int[]{22, -1}, new int[]{23, -1}, new int[]{24, 58}, new int[]{25, 26}, new int[]{32, 5}, new int[]{33, 34}, new int[]{34, 35}, new int[]{35, 32}, new int[]{36, 33}, new int[]{37, 29}, new int[]{38, 6}, new int[]{39, 5}, new int[]{129, -1}, new int[]{130, -1}, new int[]{145, -1}, new int[]{146, -1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8381e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8382f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8383g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8384h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f8385i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f8386j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o1.g0 f8387k = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8388l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8389m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f8390n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8391o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8392p = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8393q = 15;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f8394r = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8395s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f8396t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8397u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f8398v = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(nk.this.f8386j);
            nk nkVar = nk.this;
            nkVar.f8384h = 10;
            nkVar.f8397u = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nk nkVar = nk.this;
            int i2 = nkVar.f8384h - 1;
            nkVar.f8384h = i2;
            if (i2 <= 0) {
                l0.b0.p0(nkVar.f8386j);
                nk.this.f8384h = 11;
                return;
            }
            z.k.s(227, 1, 129, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                nk nkVar2 = nk.this;
                nkVar2.b3(nkVar2.f8387k.b(1, 1));
                nk nkVar3 = nk.this;
                nkVar3.d3(nkVar3.f8387k.b(2, 0));
                nk nkVar4 = nk.this;
                nkVar4.e3(nkVar4.f8387k.b(3, 1));
                nk nkVar5 = nk.this;
                nkVar5.c3(nkVar5.f8387k.b(4, 0));
                nk nkVar6 = nk.this;
                nkVar6.a3(nkVar6.f8387k.b(5, 0));
                nk nkVar7 = nk.this;
                nkVar7.o3(nkVar7.f8387k.b(15, 0));
                int i3 = pt.f9191a;
                if (i3 == 7078332 || i3 == 2294206) {
                    nk nkVar8 = nk.this;
                    nkVar8.n3(nkVar8.f8387k.b(6, 0));
                }
                if (o1.u.a0()) {
                    return;
                }
                z.k.s(227, 2, 146, 0, 0);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (nk.this.f8395s == 1) {
                z.k.s(227, 1, 144, 22);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nk nkVar = nk.this;
            int i2 = nkVar.f8397u + 1;
            nkVar.f8397u = i2;
            if (i2 % 2 == 0) {
                if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                    z.k.s(227, 1, 144, 97);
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
        this.f8387k.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        otVar.f8840q = 0;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        int i2 = pt.f9191a;
        if (i2 == 6095292 || i2 == 6488508 || i2 == 2097598 || i2 == 2163134) {
            otVar.f8832i = 1;
        }
        u0.c.f17381m.a(this.f8385i, 1);
        st.z(this.f8396t);
        l0.b0.a(this.f8398v);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 1) {
            int i4 = i2 + 2;
            st.z0(118, (bArr[i4] >> 6) & 1);
            st.z0(119, (bArr[i4] >> 7) & 1);
            return;
        }
        if (b2 == 18) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i5 = i2 + 6;
                st.z0(1, (bArr[i5] >> 6) & 1);
                st.z0(2, (bArr[i5] >> 7) & 1);
            } else {
                int i6 = i2 + 6;
                st.z0(1, (bArr[i6] >> 7) & 1);
                st.z0(2, (bArr[i6] >> 6) & 1);
            }
            int i7 = i2 + 6;
            st.z0(3, (bArr[i7] >> 5) & 1);
            st.z0(4, (bArr[i7] >> 4) & 1);
            st.z0(5, (bArr[i7] >> 3) & 1);
            st.z0(104, bArr[i2 + 5] & 255);
            int i8 = i2 + 7;
            st.z0(106, bArr[i8] & 255);
            int i9 = i2 + 8;
            st.z0(102, (bArr[i9] >> 6) & 3);
            int i10 = i2 + 10;
            st.z0(98, bArr[i10] & 255);
            st.z0(116, bArr[i2 + 4] & 255);
            st.z0(109, bArr[i8] & 255);
            st.z0(110, (bArr[i9] >> 6) & 3);
            st.z0(111, (bArr[i9] >> 4) & 3);
            int i11 = i2 + 9;
            u0.d.B3(((bArr[i11] >> 7) & 1) == 1 ? 1000 - ((bArr[i11] & 127) * 5) : ((bArr[i11] & 127) * 5) + 1000);
            if (u0.b.P == 0) {
                if (bArr[i10] != 0) {
                    st.b(1);
                    return;
                } else {
                    st.b(0);
                    return;
                }
            }
            return;
        }
        if (b2 == 22) {
            int i12 = i2 + 2;
            int i13 = i2 + 3;
            st.z0(105, ((bArr[i12] << 8) & 65280) | (bArr[i13] & 255));
            st.z0(1031, ((bArr[i12] << 8) & 65280) | (bArr[i13] & 255));
            o1.x.C(pt.f9201f, 1049, new int[]{1, (bArr[i13] & 255) | ((bArr[i12] << 8) & 65280)}, null, null);
            st.z0(107, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
            return;
        }
        if (b2 == 34) {
            this.f8379c = bArr[i2 + 2] & 255;
            int i14 = bArr[i2 + 3] & 255;
            int i15 = 0;
            while (true) {
                iArr = this.f8380d;
                if (i15 >= iArr.length) {
                    break;
                }
                int i16 = this.f8379c;
                if (i16 == iArr[i15][0]) {
                    if (i16 == 0) {
                        break;
                    }
                    this.f8378b = i15;
                    break;
                }
                i15++;
            }
            int i17 = this.f8379c;
            if (i17 == 4) {
                if (f8374w == 1 && (i14 & 255) == 1) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            if (i17 == 5) {
                if (f8374w == 1 && (i14 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i17 == 129) {
                for (int i18 = 0; i18 < (i14 & 255); i18++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                return;
            }
            if (i17 == 130) {
                for (int i19 = 0; i19 < (i14 & 255); i19++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            if (i17 == 145) {
                if (f8374w == 1) {
                    for (int i20 = 0; i20 < (i14 & 255); i20++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i17 == 146) {
                if (f8374w == 1) {
                    for (int i21 = 0; i21 < (i14 & 255); i21++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            int i22 = i14 & 255;
            if (i22 == 1) {
                if (i15 < iArr.length) {
                    l0.b0.l0(iArr[i15][1], 0);
                    return;
                }
                return;
            } else {
                if (i22 == 0) {
                    int i23 = this.f8378b;
                    if (i23 < iArr.length && i23 != 255) {
                        l0.b0.l0(iArr[i23][1], 1);
                    }
                    this.f8378b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 78) {
            st.z0(167, bArr[i2 + 2] & 255);
            st.z0(168, bArr[i2 + 3] & 255);
            st.z0(169, bArr[i2 + 4] & 255);
            st.z0(170, bArr[i2 + 6] & 255);
            return;
        }
        if (b2 == 82) {
            int i24 = i2 + 2;
            st.z0(120, (bArr[i24] >> 4) & 15);
            st.z0(121, (bArr[i24] >> 0) & 15);
            st.z0(122, (bArr[i2 + 3] >> 0) & 255);
            st.z0(123, (bArr[i2 + 4] >> 0) & 255);
            int i25 = i2 + 5;
            st.z0(124, (bArr[i25] >> 6) & 3);
            st.z0(125, (bArr[i25] >> 4) & 3);
            st.z0(126, (bArr[i25] >> 2) & 3);
            st.z0(127, (bArr[i25] >> 0) & 3);
            int i26 = i2 + 6;
            st.z0(128, (bArr[i26] >> 6) & 3);
            st.z0(129, (bArr[i26] >> 4) & 3);
            st.z0(130, (bArr[i26] >> 2) & 3);
            int i27 = i2 + 7;
            st.z0(131, (bArr[i27] >> 7) & 1);
            st.z0(132, (bArr[i27] >> 4) & 1);
            st.z0(133, (bArr[i27] >> 0) & 15);
            int i28 = i2 + 8;
            st.z0(134, (bArr[i28] >> 6) & 3);
            st.z0(135, (bArr[i28] >> 4) & 3);
            st.z0(136, (bArr[i28] >> 2) & 3);
            int i29 = (bArr[i24] >> 0) & 15;
            if (i29 != 0) {
                if (i29 == 1) {
                    st.z0(137, bArr[i2 + 10] & 255);
                    return;
                }
                if (i29 != 3) {
                    if (i29 != 15) {
                        return;
                    }
                    int i30 = i2 + 10;
                    st.z0(146, (bArr[i30] >> 7) & 1);
                    st.z0(147, (bArr[i30] >> 6) & 1);
                    st.y0(148, new String(bArr, i2 + 11, bArr[i30] & 31));
                    return;
                }
                st.z0(139, bArr[i2 + 10] & 255);
                st.z0(140, bArr[i2 + 11] & 255);
                st.z0(141, bArr[i2 + 12] & 255);
                st.z0(142, bArr[i2 + 13] & 255);
                st.z0(143, bArr[i2 + 14] & 255);
                st.z0(144, bArr[i2 + 15] & 255);
                st.z0(145, bArr[i2 + 16] & 255);
                return;
            }
            int i31 = (bArr[i24] >> 4) & 15;
            if (i31 == 1) {
                st.z0(149, bArr[i2 + 10] & 255);
                st.z0(150, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                st.z0(151, (bArr[i2 + 13] >> 7) & 1);
                return;
            }
            if (i31 == 2) {
                st.z0(152, bArr[i2 + 10] & 255);
                st.z0(153, bArr[i2 + 12] & 255);
                st.z0(154, bArr[i2 + 14] & 255);
                st.z0(155, bArr[i2 + 15] & 255);
                return;
            }
            if (i31 == 4) {
                st.z0(156, bArr[i2 + 12] & 255);
                st.z0(157, bArr[i2 + 14] & 255);
                st.z0(158, bArr[i2 + 15] & 255);
                return;
            } else {
                if (i31 != 5) {
                    return;
                }
                st.z0(159, bArr[i2 + 11] & 255);
                st.z0(160, bArr[i2 + 13] & 255);
                st.z0(161, bArr[i2 + 14] & 255);
                st.z0(162, bArr[i2 + 15] & 255);
                return;
            }
        }
        if (b2 == 103) {
            st.z0(171, bArr[i2 + 2] & 255);
            st.z0(172, bArr[i2 + 3] & 255);
            return;
        }
        if (b2 == 36) {
            int i32 = i2 + 2;
            st.z0(37, (bArr[i32] >> 3) & 1);
            st.z0(10, (bArr[i32] >> 2) & 1);
            st.z0(14, (bArr[i32] >> 0) & 3);
            int i33 = i2 + 3;
            int i34 = bArr[i33] & 255;
            int i35 = i2 + 4;
            int i36 = bArr[i35] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i34 = bArr[i35] & 255;
                i36 = bArr[i33] & 255;
            }
            int i37 = i34 & 255;
            if (i37 == 0) {
                st.z0(27, -2);
            } else if (i37 == 255) {
                st.z0(27, -3);
            } else {
                st.z0(27, i37);
            }
            int i38 = i36 & 255;
            if (i38 == 0) {
                st.z0(28, -2);
            } else if (i38 == 255) {
                st.z0(28, -3);
            } else {
                st.z0(28, i38);
            }
            int i39 = i2 + 5;
            st.z0(49, (bArr[i39] >> 7) & 1);
            st.z0(18, (bArr[i39] >> 6) & 1);
            st.z0(19, (bArr[i39] >> 5) & 1);
            st.z0(20, (bArr[i39] >> 4) & 1);
            int i40 = i2 + 6;
            st.z0(77, (bArr[i40] >> 4) & 15);
            st.z0(21, (bArr[i40] >> 0) & 15);
            int i41 = i2 + 7;
            st.z0(12, (bArr[i41] >> 7) & 1);
            st.z0(11, (bArr[i41] >> 5) & 1);
            int i42 = i2 + 8;
            st.z0(29, (bArr[i42] >> 4) & 3);
            st.z0(30, (bArr[i42] >> 0) & 3);
            int i43 = i2 + 9;
            st.z0(31, (bArr[i43] >> 4) & 3);
            st.z0(32, (bArr[i43] >> 0) & 3);
            int i44 = i2 + 10;
            st.z0(50, (bArr[i44] >> 7) & 1);
            st.z0(22, (bArr[i44] >> 6) & 1);
            st.z0(23, (bArr[i44] >> 5) & 1);
            st.z0(24, (bArr[i44] >> 4) & 1);
            int i45 = i2 + 11;
            st.z0(87, (bArr[i45] >> 4) & 15);
            st.z0(25, (bArr[i45] >> 0) & 15);
            return;
        }
        if (b2 != 37) {
            if (b2 != 97) {
                if (b2 == 98 && this.f8384h == 11) {
                    byte b3 = bArr[i2 + 2];
                    this.f8383g = b3;
                    if (b3 == 1) {
                        if (o1.u.S(a.b.Q)) {
                            return;
                        }
                        o1.u.f(a.b.R);
                        return;
                    } else {
                        if (o1.u.S(a.b.Q)) {
                            o1.u.k();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            byte b4 = bArr[i2 + 2];
            if (u0.b.f17352r0 == 0 && this.f8381e != b4) {
                this.f8381e = b4;
                if (b4 == 1) {
                    if (!o1.u.S(a.b.Q)) {
                        st.z0(173, 1);
                        this.f8382f = true;
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                    }
                } else if (b4 == 0) {
                    if (o1.u.S(a.b.Q) && this.f8382f) {
                        st.z0(173, 0);
                        a.i.a0(350L);
                        SystemProperties.set("persist.lesc.video.ignore", "false");
                        o1.u.k();
                    }
                    this.f8382f = false;
                }
            }
            u0.d.D2(bArr[i2 + 4] & 255);
            u0.d.E2(bArr[i2 + 5] & 255);
            u0.d.F2(bArr[i2 + 6] & 255);
            u0.d.G2(bArr[i2 + 7] & 255);
            u0.d.R2(bArr[i2 + 8] & 255);
            u0.d.S2(bArr[i2 + 9] & 255);
            u0.d.T2(bArr[i2 + 10] & 255);
            u0.d.U2(bArr[i2 + 11] & 255);
            st.l(bArr[i2 + 13], bArr[i2 + 12], true, 780);
            int i46 = i2 + 3;
            l0.c0.N1((bArr[i46] >> 0) & 1, (bArr[i46] >> 1) & 1, 0);
            return;
        }
        int i47 = i2 + 2;
        st.z0(10, (bArr[i47] >> 7) & 1);
        st.z0(11, (bArr[i47] >> 6) & 1);
        st.z0(12, (bArr[i47] >> 4) & 3);
        st.z0(13, (bArr[i47] >> 2) & 3);
        st.z0(65, (bArr[i47] >> 1) & 1);
        st.z0(16, (bArr[i47] >> 0) & 1);
        int i48 = i2 + 3;
        st.z0(15, (bArr[i48] >> 7) & 1);
        st.z0(62, (bArr[i48] >> 6) & 1);
        int i49 = i2 + 4;
        st.z0(18, (bArr[i49] >> 7) & 1);
        st.z0(19, (bArr[i49] >> 6) & 1);
        st.z0(20, (bArr[i49] >> 5) & 1);
        st.z0(21, (bArr[i49] >> 0) & 15);
        int i50 = i2 + 5;
        int i51 = bArr[i50] & 255;
        int i52 = i2 + 6;
        int i53 = bArr[i52] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i51 = bArr[i52] & 255;
            i53 = bArr[i50] & 255;
        }
        int i54 = i51 & 255;
        if (i54 == 0) {
            st.z0(27, -2);
        } else if (i54 == 128) {
            st.z0(27, -3);
        } else if (i54 < 32 || i54 > 64) {
            st.z0(27, -1);
        } else {
            st.z0(27, i54);
        }
        int i55 = i53 & 255;
        if (i55 == 0) {
            st.z0(28, -2);
        } else if (i55 == 128) {
            st.z0(28, -3);
        } else if (i55 < 32 || i55 > 64) {
            st.z0(28, -1);
        } else {
            st.z0(28, i55);
        }
        int i56 = i2 + 8;
        st.z0(49, (bArr[i56] >> 7) & 1);
        st.z0(33, (bArr[i56] >> 6) & 1);
        if ((bArr[i2 + 9] & 255) == 120) {
            int i57 = i2 + 10;
            st.z0(22, (bArr[i57] >> 7) & 1);
            st.z0(23, (bArr[i57] >> 6) & 1);
            st.z0(24, (bArr[i57] >> 5) & 1);
            st.z0(25, (bArr[i57] >> 0) & 15);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8387k.j();
        u0.c.f17381m.d(this.f8385i);
        st.q0(this.f8396t);
        l0.b0.o0(this.f8398v);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 174) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                c3(iArr[0]);
                break;
            case 1:
                z.k.s(227, 2, -110, iArr[0], 0);
                break;
            case 2:
                z.k.s(227, 2, PackageManager.INSTALL_PARSE_FAILED_MANIFEST_EMPTY, iArr[0], 0);
                break;
            case 3:
                z.k.s(227, 1, -119, iArr[0]);
                break;
            case 4:
                int i3 = iArr[0];
                if (i3 == 1) {
                    b3(iArr[1]);
                    break;
                } else if (i3 == 2) {
                    d3(iArr[1]);
                    break;
                } else if (i3 == 3) {
                    e3(iArr[1]);
                    break;
                } else if (i3 == 4) {
                    a3(iArr[1]);
                    break;
                } else if (i3 == 5) {
                    o3(iArr[1]);
                    break;
                }
                break;
            case 5:
                z.k.s(227, 13, -80, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7], iArr[8], 0, 0, 0, 0);
                break;
            case 6:
                this.f8395s = iArr[0];
                break;
            case 7:
                z.k.s(227, 3, -63, iArr[0], iArr[1], iArr[2]);
                break;
            case 8:
                z.k.s(227, 2, -62, iArr[0], iArr[1]);
                break;
            case 9:
                z.k.s(227, 2, -78, iArr[0], iArr[1]);
                break;
            case 10:
                st.z0(163, 0);
                st.z0(165, iArr[0]);
                break;
            case 11:
                if ((iArr[0] & 255) == 251) {
                    n3(iArr[1]);
                }
                break;
            case 12:
                z.k.s(227, 2, -79, iArr[0], iArr[1]);
                break;
            case 13:
                z.k.s(227, 2, -114, iArr[0], iArr[1]);
                break;
        }
    }

    public final void a3(int i2) {
        A = i2;
        st.z0(117, i2);
        int iB = this.f8387k.b(5, 0);
        int i3 = A;
        if (iB != i3) {
            this.f8387k.g(5, i3);
        }
    }

    public final void b3(int i2) {
    }

    public final void c3(int i2) {
        f8377z = i2;
        st.z0(112, i2);
        z.k.s(227, 1, -121, i2);
        int iB = this.f8387k.b(4, 0);
        int i3 = f8377z;
        if (iB != i3) {
            this.f8387k.g(4, i3);
        }
    }

    public final void d3(int i2) {
        f8375x = i2;
        st.z0(114, i2);
        int iB = this.f8387k.b(2, 0);
        int i3 = f8375x;
        if (iB != i3) {
            this.f8387k.g(2, i3);
            SystemProperties.set("persist.sys.splitscreenon", String.format(Locale.US, "%d", Integer.valueOf(f8375x)));
        }
    }

    public final void e3(int i2) {
        f8376y = i2;
        st.z0(115, i2);
        st.z0(1038, f8376y);
        int iB = this.f8387k.b(3, 1);
        int i3 = f8376y;
        if (iB != i3) {
            this.f8387k.g(3, i3);
        }
    }

    public final void n3(int i2) {
        st.z0(166, i2);
        B = i2;
        int iB = this.f8387k.b(6, 0);
        int i3 = B;
        if (iB != i3) {
            this.f8387k.g(6, i3);
            SystemProperties.set("persist.sys.penneltype", String.format(Locale.US, "%d", Integer.valueOf(B)));
        }
    }

    public final void o3(int i2) {
        st.z0(164, i2);
        f8374w = i2;
        int iB = this.f8387k.b(15, 0);
        int i3 = f8374w;
        if (iB != i3) {
            this.f8387k.g(15, i3);
        }
    }
}
