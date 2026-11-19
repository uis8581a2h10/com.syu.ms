package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class br extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3789b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3792e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3790c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3791d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{9, 13}, new int[]{10, 18}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3793f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f3794g = {new int[]{1, 0}, new int[]{3, 12}, new int[]{4, 18}, new int[]{6, 2}, new int[]{14, 8}, new int[]{15, 7}, new int[]{17, 3}, new int[]{18, 4}, new int[]{20, 13}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        int i2 = pt.f9191a;
        if (i2 == 7209414) {
            otVar.f8832i = 0;
            otVar.f8824a = null;
        } else {
            if (i2 != 7274950) {
                return;
            }
            otVar.f8832i = 1;
            otVar.f8824a = new String[]{"com.syu.canbus"};
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 40) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
        }
        if (b2 == 48) {
            st.m(bArr[i2 + 3], bArr[i2 + 2], 7784, false, 5943);
            return;
        }
        if (b2 == 64) {
            int i7 = i2 + 2;
            st.z0(98, (bArr[i7] >> 5) & 1);
            st.z0(99, (bArr[i7] >> 3) & 3);
            st.z0(100, (bArr[i7] >> 2) & 1);
            st.z0(101, (bArr[i7] >> 0) & 3);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i8 = i2 + 3;
            l0.c0.a((bArr[i8] >> 3) & 1, (bArr[i8] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i8] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 33:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f3790c = b4 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f3791d;
                    if (i9 < iArr.length) {
                        int i10 = this.f3790c;
                        if (i10 != iArr[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f3789b = i9;
                        }
                    }
                }
                if (this.f3790c != 9) {
                    int i11 = b5 & 255;
                    if (i11 != 1) {
                        if (i11 == 0) {
                            int i12 = this.f3789b;
                            if (i12 < iArr.length && i12 != 255) {
                                l0.b0.l0(iArr[i12][1], 1);
                            }
                            this.f3789b = 255;
                        }
                    } else if (i9 < iArr.length) {
                        l0.b0.l0(iArr[i9][1], 0);
                    }
                } else if ((b5 & 255) == 1) {
                    int i13 = h0.c.E;
                    if (i13 == 3 || i13 == 5) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    }
                }
                break;
            case 34:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                this.f3793f = b6 & 255;
                int i14 = 0;
                while (true) {
                    iArr2 = this.f3794g;
                    if (i14 < iArr2.length) {
                        int i15 = this.f3793f;
                        if (i15 != iArr2[i14][0]) {
                            i14++;
                        } else if (i15 != 0) {
                            this.f3792e = i14;
                        }
                    }
                }
                int i16 = b7 & 255;
                if (i16 != 1) {
                    if (i16 == 0) {
                        int i17 = this.f3792e;
                        if (i17 < iArr2.length && i17 != 255) {
                            l0.b0.l0(iArr2[i17][1], 1);
                        }
                        this.f3792e = 255;
                    }
                } else if (i14 < iArr2.length) {
                    l0.b0.l0(iArr2[i14][1], 0);
                }
                break;
            case 35:
                byte b8 = bArr[i2 + 2];
                st.z0(10, (b8 >> 7) & 1);
                st.z0(11, (b8 >> 6) & 1);
                st.z0(12, (b8 >> 5) & 1);
                st.z0(53, (b8 >> 4) & 1);
                st.z0(16, (b8 >> 1) & 1);
                st.z0(15, (b8 >> 0) & 1);
                byte b9 = bArr[i2 + 3];
                if (b9 != 0) {
                    if (b9 == 1) {
                        i4 = 0;
                        i6 = 1;
                    } else if (b9 == 2) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (b9 == 3) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (b9 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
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
                st.z0(77, b9 & 255);
                st.z0(21, bArr[i2 + 4] & 255);
                int i18 = i2 + 5;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 6;
                int i21 = bArr[i20] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i19 = bArr[i20] & 255;
                    i21 = bArr[i18] & 255;
                }
                if (i19 == 0) {
                    st.z0(27, -2);
                } else if (i19 == 254) {
                    st.z0(27, -1);
                } else if (i19 != 255) {
                    st.z0(27, i19);
                } else {
                    st.z0(27, -3);
                }
                if (i21 == 0) {
                    st.z0(28, -2);
                } else if (i21 == 254) {
                    st.z0(28, -1);
                } else if (i21 == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i21);
                }
                break;
            case 36:
                u0.d.R2(l0.c0.k1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.k1(bArr[i2 + 5] & 255));
                break;
            case 37:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                if (i23 == 0 && i25 == 0 && i27 == 0 && i29 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i25;
                l0.c0.f13059i = i27;
                l0.c0.f13060j = i29;
                u0.d.D2(l0.c0.k1(bArr[i22] & 255));
                u0.d.E2(l0.c0.E0(bArr[i24] & 255));
                u0.d.F2(l0.c0.E0(bArr[i26] & 255));
                u0.d.G2(l0.c0.k1(bArr[i28] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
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
            z.k.s(227, 128, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 144, 1, iArr[0]);
        }
    }
}
