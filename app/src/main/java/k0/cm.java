package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class cm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4167c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4168d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 1}, new int[]{11, 12}};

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
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f4167c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f4168d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f4167c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f4166b = i4;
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
                    int i7 = this.f4166b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f4166b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            int i8 = i2 + 2;
            if ((bArr[i8] & 1) == 1) {
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (bArr[i8] >> 7) & 1);
                    st.z0(2, (bArr[i8] >> 6) & 1);
                } else {
                    st.z0(1, (bArr[i8] >> 6) & 1);
                    st.z0(2, (bArr[i8] >> 7) & 1);
                }
                st.z0(3, (bArr[i8] >> 4) & 1);
                st.z0(4, (bArr[i8] >> 5) & 1);
                st.z0(5, (bArr[i8] >> 3) & 1);
                st.z0(0, (bArr[i8] >> 2) & 1);
                return;
            }
            return;
        }
        if (b2 != 39) {
            if (b2 == 41) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 8600);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 != 53) {
                if (b2 != 54) {
                    return;
                }
                st.z0(106, bArr[i2 + 2] & 255);
                st.z0(107, bArr[i2 + 3] & 255);
                st.z0(108, bArr[i2 + 4] & 255);
                st.z0(109, bArr[i2 + 5] & 255);
                return;
            }
            st.z0(99, bArr[i2 + 2] & 255);
            st.z0(100, bArr[i2 + 3] & 255);
            st.z0(101, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(102, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(103, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | (65280 & (bArr[i2 + 10] << 8)) | (bArr[i2 + 11] & 255));
            int i9 = i2 + 12;
            st.z0(104, (bArr[i9] >> 7) & 1);
            st.z0(105, (bArr[i9] >> 6) & 1);
            int i10 = bArr[i2 + 8] & 255;
            if (i10 == 255) {
                u0.d.A3(0);
                return;
            } else {
                u0.d.A3((i10 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                return;
            }
        }
        int i11 = i2 + 2;
        st.z0(10, (bArr[i11] >> 7) & 1);
        st.z0(11, (bArr[i11] >> 6) & 1);
        st.z0(12, (bArr[i11] >> 5) & 1);
        st.z0(13, (bArr[i11] >> 3) & 1);
        st.z0(14, (bArr[i11] >> 2) & 1);
        st.z0(72, (bArr[i11] >> 1) & 1);
        int i12 = i2 + 3;
        st.z0(18, (bArr[i12] >> 7) & 1);
        st.z0(20, (bArr[i12] >> 5) & 1);
        st.z0(22, (bArr[i12] >> 4) & 1);
        st.z0(24, (bArr[i12] >> 3) & 1);
        int i13 = i2 + 4;
        int i14 = bArr[i13] & 255;
        int i15 = i2 + 5;
        int i16 = bArr[i15] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i14 = bArr[i15] & 255;
            i16 = bArr[i13] & 255;
        }
        if (i14 == 0) {
            st.z0(27, -2);
        } else if (i14 != 32) {
            st.z0(27, i14);
        } else {
            st.z0(27, -3);
        }
        if (i16 == 0) {
            st.z0(28, -2);
        } else if (i16 != 32) {
            st.z0(28, i16);
        } else {
            st.z0(28, -3);
        }
        int i17 = i2 + 6;
        st.z0(16, (bArr[i17] >> 6) & 1);
        st.z0(65, (bArr[i17] >> 7) & 1);
        st.z0(37, (bArr[i17] >> 0) & 1);
        st.z0(21, bArr[i2 + 8] & 255);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 112) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 144, 2, iArr[0], iArr[1]);
    }
}
