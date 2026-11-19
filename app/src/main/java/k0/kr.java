package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class kr extends nt {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f7345m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f7346n = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7349d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f7347b = new int[5][];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f7348c = new int[15][];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7350e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f7351f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 33}, new int[]{4, 32}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 15}, new int[]{19, 34}, new int[]{20, 35}, new int[]{21, 6}, new int[]{22, 29}, new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 3}, new int[]{132, 4}, new int[]{133, 3}, new int[]{134, 4}, new int[]{135, 0}, new int[]{136, 2}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7352g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7353h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7354i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7355j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o1.g0 f7356k = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f7357l = 1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(kr.this.f7355j);
            kr.this.f7353h = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kr krVar = kr.this;
            int i2 = krVar.f7353h - 1;
            krVar.f7353h = i2;
            if (i2 <= 0) {
                l0.b0.p0(krVar.f7355j);
                kr.this.f7353h = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                kr krVar2 = kr.this;
                krVar2.d3(krVar2.f7356k.b(1, 1));
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f7354i, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i4 = i2 + 2;
            int i5 = bArr[i4] & 255;
            int i6 = i2 + 3;
            int i7 = bArr[i6] & 255;
            int i8 = i2 + 4;
            int i9 = bArr[i8] & 255;
            int i10 = i2 + 5;
            int i11 = bArr[i10] & 255;
            if (i5 == 0 && i7 == 0 && i9 == 0 && i11 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i5 || l0.c0.f13058h != i7 || l0.c0.f13059i != i9 || l0.c0.f13060j != i11) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i5;
            l0.c0.f13058h = i7;
            l0.c0.f13059i = i9;
            l0.c0.f13060j = i11;
            u0.d.D2(l0.c0.V0(bArr[i4] & 255));
            u0.d.E2(l0.c0.V0(bArr[i6] & 255));
            u0.d.F2(l0.c0.V0(bArr[i8] & 255));
            u0.d.G2(l0.c0.V0(bArr[i10] & 255));
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.V0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.V0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.V0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.V0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 39) {
            int i12 = (bArr[i2 + 2] & 255) << 24;
            for (int i13 = 0; i13 < 15; i13++) {
                int i14 = i2 + (i13 * 2);
                int[] iArr2 = {i13, (bArr[i14 + 4] & 255) | ((bArr[i14 + 3] & 255) << 8) | i12};
                if (st.D0(105, iArr2, this.f7348c[i13])) {
                    this.f7348c[i13] = iArr2;
                }
            }
            return;
        }
        if (b2 == 41) {
            if (this.f7352g) {
                return;
            }
            st.k(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 500);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 50) {
            int i15 = (bArr[i2 + 2] >> 3) & 1;
            if (f7345m != i15) {
                f7345m = i15;
                if (st.l0()) {
                    if (f7345m == 1) {
                        u0.i.l3().h4(131072, true);
                        return;
                    } else {
                        u0.i.l3().h4(131072, false);
                        return;
                    }
                }
                if (f7345m == 1) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
            return;
        }
        if (b2 == 125) {
            int i16 = bArr[i2 + 2] & 255;
            if (i16 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i17 = i2 + 3;
                    l0.c0.b((bArr[i17] >> 3) & 1, (bArr[i17] >> 4) & 1, 0);
                } else {
                    int i18 = i2 + 3;
                    l0.c0.a((bArr[i18] >> 3) & 1, (bArr[i18] >> 4) & 1, 0);
                }
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i2 + 3] & 255}, null, null);
                return;
            }
            if (i16 == 6) {
                o1.x[] xVarArr = pt.f9201f;
                int i19 = i2 + 3;
                o1.x.C(xVarArr, 1049, new int[]{12, (bArr[i19] >> 6) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{3, (bArr[i19] >> 0) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{4, (bArr[i2 + 4] >> 0) & 15}, null, null);
                return;
            }
            if (i16 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f7352g = true;
                return;
            } else if (i16 == 3) {
                int i20 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i20);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i20}, null, null);
                return;
            } else {
                if (i16 != 4) {
                    return;
                }
                o1.x.C(pt.f9201f, 1049, new int[]{5, ((bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280)) / 10}, null, null);
                return;
            }
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f7350e = b3 & 255;
                int i21 = 0;
                while (true) {
                    iArr = this.f7351f;
                    if (i21 < iArr.length) {
                        int i22 = this.f7350e;
                        if (i22 != iArr[i21][0]) {
                            i21++;
                        } else if (i22 != 0) {
                            this.f7349d = i21;
                        }
                    }
                }
                int i23 = b4 & 255;
                if (i23 == 1) {
                    if (i21 < iArr.length) {
                        l0.b0.l0(iArr[i21][1], 0);
                    }
                } else if (i23 == 0) {
                    int i24 = this.f7349d;
                    if (i24 < iArr.length && i24 != 255) {
                        l0.b0.l0(iArr[i24][1], 1);
                    }
                    this.f7349d = 255;
                }
                break;
            case 33:
                int i25 = (bArr[i2 + 8] & 255) << 24;
                st.z0(98, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255) | i25);
                st.z0(99, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(100, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8) | i25);
                break;
            case 34:
                int i26 = i2 + 2;
                int i27 = (bArr[i26] & 255) << 24;
                int i28 = (bArr[i2 + 4] & 255) | ((bArr[i2 + 3] & 255) << 8);
                if (i28 == 65535) {
                    i28 = 0;
                }
                st.z0(101, i27 | i28);
                st.z0(104, bArr[i26] & 255);
                break;
            case 35:
                int i29 = (bArr[i2 + 2] & 255) << 24;
                int i30 = ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255);
                if (i30 == 65535) {
                    i30 = 0;
                }
                st.z0(102, i30 | i29);
                for (int i31 = 0; i31 < 5; i31++) {
                    int i32 = i2 + (i31 * 2);
                    int[] iArr3 = {i31, (bArr[i32 + 6] & 255) | ((bArr[i32 + 5] & 255) << 8) | i29};
                    if (st.D0(103, iArr3, this.f7347b[i31])) {
                        this.f7347b[i31] = iArr3;
                    }
                }
                break;
            case 36:
                int i33 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i33 >> 6) & 1);
                    st.z0(1, (i33 >> 7) & 1);
                } else {
                    st.z0(2, (i33 >> 7) & 1);
                    st.z0(1, (i33 >> 6) & 1);
                }
                st.z0(4, (i33 >> 5) & 1);
                st.z0(3, (i33 >> 4) & 1);
                st.z0(5, (i33 >> 3) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7354i);
        l0.b0.p0(this.f7355j);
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
        if (i2 == 0) {
            if (iArr[0] != 57) {
                z.k.s(227, 131, 2, iArr[0], iArr[1]);
                return;
            } else {
                d3(iArr[1]);
            }
        }
        switch (i2) {
            case 8:
                c3(8, 0);
                break;
            case 9:
                c3(9, 0);
                break;
            case 10:
                c3(10, 0);
                break;
        }
    }

    public final void c3(int i2, int i3) {
        z.k.s(227, -125, 2, (byte) i2, (byte) i3);
    }

    public final void d3(int i2) {
        st.z0(106, i2);
        f7346n = i2;
        z.k.s(227, 131, 2, 57, i2);
        int iB = this.f7356k.b(1, 1);
        int i3 = f7346n;
        if (iB != i3) {
            this.f7356k.g(1, i3);
        }
    }
}
