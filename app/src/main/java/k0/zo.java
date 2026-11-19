package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class zo extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12981c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12982d = {new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 18}, new int[]{5, 26}, new int[]{7, 7}, new int[]{8, 8}, new int[]{9, 32}, new int[]{10, 33}, new int[]{11, 34}, new int[]{12, 35}, new int[]{13, 29}, new int[]{14, 12}, new int[]{15, 7}, new int[]{16, 8}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12981c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f12982d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f12981c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f12980b = i7;
                    break;
                }
                i7++;
            }
            int i9 = this.f12981c;
            if (i9 == 15) {
                for (int i10 = 0; i10 < (b4 & 255); i10++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
                return;
            }
            if (i9 == 16) {
                for (int i11 = 0; i11 < (b4 & 255); i11++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                return;
            }
            int i12 = b4 & 255;
            if (i12 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i12 == 0) {
                    int i13 = this.f12980b;
                    if (i13 < iArr.length && i13 != 255) {
                        l0.b0.l0(iArr[i13][1], 1);
                    }
                    this.f12980b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 != 8) {
            if (b2 == 127) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 4) {
                u0.d.R2(l0.c0.v1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.v1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.v1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.v1(bArr[i2 + 5] & 255));
                return;
            }
            if (b2 == 5) {
                int i14 = i2 + 2;
                st.j(127 & (bArr[i14] >> 1), 0, bArr[i14] & 1, 48);
                return;
            } else {
                if (b2 != 6) {
                    return;
                }
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 6) & 1);
                    st.z0(2, (b5 >> 7) & 1);
                } else {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                }
                st.z0(4, (b5 >> 4) & 1);
                st.z0(3, (b5 >> 5) & 1);
                return;
            }
        }
        int i15 = i2 + 2;
        st.z0(10, (bArr[i15] >> 7) & 1);
        st.z0(11, (bArr[i15] >> 6) & 1);
        st.z0(12, (bArr[i15] >> 5) & 1);
        st.z0(65, (bArr[i15] >> 0) & 1);
        int i16 = bArr[i2 + 3] & 255;
        if (i16 != 1) {
            if (i16 == 2) {
                i4 = 0;
                i6 = 1;
            } else if (i16 == 3) {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            } else if (i16 == 4) {
                i6 = 0;
                i4 = 1;
                i5 = 1;
            } else if (i16 != 5) {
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
        st.z0(21, bArr[i2 + 4] & 255);
        int i17 = i2 + 5;
        int i18 = bArr[i17] & 255;
        int i19 = i2 + 6;
        int i20 = bArr[i19] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i18 = bArr[i19] & 255;
            i20 = bArr[i17] & 255;
        }
        if (i18 == 0) {
            st.z0(27, -2);
        } else if (i18 == 16) {
            st.z0(27, -3);
        } else {
            st.z0(27, i18);
        }
        if (i20 == 0) {
            st.z0(28, -2);
        } else if (i20 == 16) {
            st.z0(28, -3);
        } else {
            st.z0(28, i20);
        }
        int i21 = bArr[i2 + 7] & 255;
        if (i21 == 255 || i21 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i21 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
