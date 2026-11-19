package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ss extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10402c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10403d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 0}, new int[]{10, 5}, new int[]{11, 6}, new int[]{12, 63}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10404e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f10405f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f10406g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ss.this.f10406g);
            ss.this.f10404e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ss ssVar = ss.this;
            int i2 = ssVar.f10404e - 1;
            ssVar.f10404e = i2;
            if (i2 <= 0) {
                l0.b0.p0(ssVar.f10406g);
                ss.this.f10404e = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 48);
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
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
        u0.c.f17381m.a(this.f10405f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b2 = bArr[i2];
        if (b2 == 41) {
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 540);
        }
        if (b2 == 64) {
            st.z0(110, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
            st.z0(111, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(112, bArr[i2 + 6] & 255);
            st.z0(113, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(114, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            int i10 = i2 + 2;
            st.z0(98, (bArr[i10] >> 7) & 1);
            st.z0(99, (bArr[i10] >> 0) & 7);
            st.z0(100, (bArr[i2 + 3] >> 0) & 255);
            int i11 = i2 + 4;
            st.z0(101, (bArr[i11] >> 7) & 1);
            st.z0(102, (bArr[i11] >> 6) & 1);
            int i12 = i2 + 5;
            st.z0(103, (bArr[i12] >> 7) & 1);
            st.z0(104, (bArr[i12] >> 6) & 1);
            st.z0(105, (bArr[i12] >> 5) & 1);
            st.z0(106, (bArr[i12] >> 4) & 1);
            st.z0(107, (bArr[i12] >> 0) & 3);
            int i13 = i2 + 6;
            st.z0(108, (bArr[i13] >> 7) & 1);
            st.z0(109, (bArr[i13] >> 0) & 127);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f10402c = b3 & 255;
                int i14 = 0;
                while (true) {
                    iArr = this.f10403d;
                    if (i14 < iArr.length) {
                        int i15 = this.f10402c;
                        if (i15 != iArr[i14][0]) {
                            i14++;
                        } else if (i15 != 0) {
                            this.f10401b = i14;
                        }
                    }
                }
                if (this.f10402c == 5) {
                    if ((b4 & 255) == 1) {
                        int i16 = h0.c.E;
                        if (i16 != 3) {
                            if (i16 == 4) {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                            } else if (i16 != 5) {
                                if (u0.i.l3().r3()) {
                                    l0.b0.l0(26, 0);
                                    l0.b0.l0(26, 1);
                                }
                            }
                        }
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                    break;
                } else {
                    int i17 = b4 & 255;
                    if (i17 != 1) {
                        if (i17 == 0) {
                            int i18 = this.f10401b;
                            if (i18 < iArr.length && i18 != 255) {
                                l0.b0.l0(iArr[i18][1], 1);
                            }
                            this.f10401b = 255;
                        }
                    } else if (i14 < iArr.length) {
                        l0.b0.l0(iArr[i14][1], 0);
                    }
                }
                break;
            case 33:
                int i19 = bArr[i2 + 2] & 255;
                int i20 = bArr[i2 + 3] & 255;
                int i21 = bArr[i2 + 4] & 255;
                st.z0(10, (i19 >> 7) & 1);
                st.z0(11, (i19 >> 6) & 1);
                st.z0(12, (i19 >> 5) & 1);
                st.z0(63, (i19 >> 4) & 1);
                st.z0(13, (i19 >> 3) & 1);
                st.z0(16, (i19 >> 1) & 1);
                st.z0(65, (i19 >> 0) & 1);
                if (i20 != 1) {
                    if (i20 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i20 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i20 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(21, i21 & 255);
                int i22 = bArr[i2 + 5] & 255;
                if (i22 == 1) {
                    st.z0(27, -2);
                } else if (i22 != 17) {
                    st.z0(27, (i22 * 10) + 160);
                } else {
                    st.z0(27, -3);
                }
                break;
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
                if (u0.b.f17342o == 0) {
                    if (l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) {
                        if (i24 != 0 || i26 != 0 || i28 != 0 || i30 != 0) {
                            u0.d.C2(1);
                        } else if (u0.b.f17345p == 1) {
                            l0.c0.f13061k = 2;
                            l0.b0.b(l0.c0.f13062l);
                        }
                    }
                    l0.c0.f13057g = i24;
                    l0.c0.f13058h = i26;
                    l0.c0.f13059i = i28;
                    l0.c0.f13060j = i30;
                }
                u0.d.D2(l0.c0.E0(bArr[i23] & 255));
                u0.d.E2(l0.c0.E0(bArr[i25] & 255));
                u0.d.F2(l0.c0.E0(bArr[i27] & 255));
                u0.d.G2(l0.c0.E0(bArr[i29] & 255));
                break;
            case 36:
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    int i31 = i2 + 2;
                    st.z0(1, (bArr[i31] >> 7) & 1);
                    st.z0(2, (bArr[i31] >> 6) & 1);
                } else {
                    int i32 = i2 + 2;
                    st.z0(1, (bArr[i32] >> 6) & 1);
                    st.z0(2, (bArr[i32] >> 7) & 1);
                }
                int i33 = i2 + 2;
                st.z0(3, (bArr[i33] >> 4) & 1);
                st.z0(4, (bArr[i33] >> 5) & 1);
                st.z0(5, (bArr[i33] >> 3) & 1);
                st.z0(0, (bArr[i33] >> 2) & 1);
                break;
            case 37:
                st.z0(44, bArr[i2 + 2] & 255);
                int i34 = bArr[i2 + 3] & 255;
                if (i34 != 1) {
                    if (i34 == 2) {
                        i7 = 0;
                        i9 = 1;
                    } else if (i34 == 3) {
                        i7 = 0;
                        i9 = 0;
                        i8 = 1;
                    } else if (i34 != 4) {
                        i7 = 0;
                        i9 = 0;
                    } else {
                        i9 = 0;
                        i7 = 1;
                        i8 = 1;
                    }
                    i8 = i9;
                } else {
                    i7 = 0;
                    i8 = 0;
                    i9 = 1;
                }
                st.z0(48, i7);
                st.z0(46, i9);
                st.z0(47, i8);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f10405f);
        l0.b0.p0(this.f10406g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 115) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -112, 1, iArr[0]);
        } else if (i2 == 1) {
            z.k.s(227, -96, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, -88, 2, iArr[0], iArr[1]);
        }
    }
}
