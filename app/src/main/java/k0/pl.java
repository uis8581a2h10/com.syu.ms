package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class pl extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9030b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9033e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9031c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9032d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 13}, new int[]{7, 12}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9034f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f9035g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{7, 12}};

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
        otVar.f8832i = 0;
        otVar.f8835l = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f9031c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f9032d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f9031c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f9030b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f9030b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f9030b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 2) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f9034f = b5 & 255;
            int i8 = 0;
            while (true) {
                iArr2 = this.f9035g;
                if (i8 >= iArr2.length) {
                    break;
                }
                int i9 = this.f9034f;
                if (i9 == iArr2[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f9033e = i8;
                    break;
                }
                i8++;
            }
            int i10 = b6 & 255;
            if (i10 == 1) {
                if (i8 < iArr2.length) {
                    l0.b0.l0(iArr2[i8][1], 0);
                    return;
                }
                return;
            } else {
                if (i10 == 0) {
                    int i11 = this.f9033e;
                    if (i11 < iArr2.length && i11 != 255) {
                        l0.b0.l0(iArr2[i11][1], 1);
                    }
                    this.f9033e = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 3) {
            int i12 = i2 + 2;
            st.z0(10, (bArr[i12] >> 7) & 1);
            st.z0(12, (bArr[i12] >> 5) & 3);
            st.z0(21, (bArr[i12] >> 0) & 15);
            int i13 = i2 + 3;
            st.z0(65, (bArr[i13] >> 7) & 1);
            st.z0(18, (bArr[i13] >> 6) & 1);
            st.z0(19, (bArr[i13] >> 5) & 1);
            st.z0(20, (bArr[i13] >> 4) & 1);
            st.z0(16, (bArr[i13] >> 3) & 1);
            int i14 = i2 + 4;
            st.z0(13, (bArr[i14] >> 7) & 1);
            st.z0(14, (bArr[i14] >> 6) & 1);
            st.z0(11, 3 & (bArr[i14] >> 4));
            int i15 = i2 + 5;
            st.z0(56, (bArr[i15] >> 7) & 1);
            int i16 = bArr[i15] & 127;
            int i17 = i2 + 6;
            int i18 = bArr[i17] & 127;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i16 = bArr[i17] & 127;
                i18 = bArr[i15] & 127;
            }
            if (i16 == 0) {
                st.z0(27, -2);
            } else if (i16 != 127) {
                st.z0(27, i16);
            } else {
                st.z0(27, -3);
            }
            if (i18 == 0) {
                st.z0(28, -2);
            } else if (i18 != 127) {
                st.z0(28, i18);
            } else {
                st.z0(28, -3);
            }
            int i19 = i2 + 7;
            st.z0(29, (bArr[i19] >> 4) & 15);
            st.z0(30, (bArr[i19] >> 0) & 15);
            return;
        }
        if (b2 == 5) {
            int i20 = bArr[i2 + 2] & 255;
            if (i20 != 5) {
                switch (i20) {
                    case 80:
                        st.z0(98, (bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8)) | ((bArr[i2 + 3] << 16) & Spanned.SPAN_PRIORITY));
                        break;
                    case 81:
                        st.z0(99, (bArr[i2 + 4] & 255) | (65280 & (bArr[i2 + 3] << 8)));
                        break;
                    case 82:
                        st.z0(100, bArr[i2 + 3] & 255);
                        break;
                }
                return;
            }
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i21 = i2 + 3;
                st.z0(1, (bArr[i21] >> 6) & 1);
                st.z0(2, (bArr[i21] >> 7) & 1);
            } else {
                int i22 = i2 + 3;
                st.z0(1, (bArr[i22] >> 7) & 1);
                st.z0(2, (bArr[i22] >> 6) & 1);
            }
            int i23 = i2 + 3;
            st.z0(3, (bArr[i23] >> 5) & 1);
            st.z0(4, (bArr[i23] >> 4) & 1);
            st.z0(5, (bArr[i23] >> 2) & 1);
            st.z0(0, (bArr[i23] >> 3) & 1);
            return;
        }
        if (b2 == 6) {
            st.i(bArr[i2 + 7], bArr[i2 + 6], true, 540);
            return;
        }
        if (b2 != 7) {
            if (b2 != 48) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i24 = i2 + 2;
        int i25 = bArr[i24] & 255;
        int i26 = i2 + 3;
        int i27 = bArr[i26] & 255;
        int i28 = i2 + 4;
        int i29 = bArr[i28] & 255;
        int i30 = i2 + 5;
        int i31 = bArr[i30] & 255;
        if (i25 == 0 && i27 == 0 && i29 == 0 && i31 == 0) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i25 || l0.c0.f13058h != i27 || l0.c0.f13059i != i29 || l0.c0.f13060j != i31) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i25;
        l0.c0.f13058h = i27;
        l0.c0.f13059i = i29;
        l0.c0.f13060j = i31;
        u0.d.D2(l0.c0.L0(bArr[i24] & 255));
        u0.d.E2(l0.c0.L0(bArr[i26] & 255));
        u0.d.F2(l0.c0.L0(bArr[i28] & 255));
        u0.d.G2(l0.c0.L0(bArr[i30] & 255));
        u0.d.R2(l0.c0.L0(bArr[i2 + 6] & 255));
        u0.d.S2(l0.c0.L0(bArr[i2 + 7] & 255));
        u0.d.T2(l0.c0.L0(bArr[i2 + 8] & 255));
        u0.d.U2(l0.c0.L0(bArr[i2 + 9] & 255));
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 101) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
