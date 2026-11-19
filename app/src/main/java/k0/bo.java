package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class bo extends nt {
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
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 36) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(3, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
            return;
        }
        if (b2 == 41) {
            int i8 = i2 + 3;
            int i9 = i2 + 2;
            if ((((bArr[i8] << 8) & 65280) | (bArr[i9] & 255)) == 32768) {
                st.i(0, 0, true, 5696);
                return;
            } else {
                st.i(bArr[i9], bArr[i8], true, 5696);
                return;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 85) {
            if (b2 == 104) {
                st.z0(110, (bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280));
                return;
            }
            if (b2 == 107) {
                st.z0(107, ((bArr[i2 + 5] << 24) & (-16777216)) | ((bArr[i2 + 4] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                st.z0(108, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(109, (bArr[i2 + 8] & 255) | ((bArr[i2 + 9] << 8) & 65280));
                return;
            } else {
                if (b2 != 110) {
                    return;
                }
                st.z0(98, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                st.z0(99, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(100, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(101, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 8] & 255));
                int i10 = i2 + 10;
                st.z0(103, (bArr[i10] >> 4) & 15);
                st.z0(102, (bArr[i10] >> 0) & 15);
                int i11 = i2 + 11;
                st.z0(105, (bArr[i11] >> 4) & 15);
                st.z0(104, (bArr[i11] >> 0) & 15);
                return;
            }
        }
        int i12 = i2 + 2;
        int i13 = bArr[i12] & 255;
        int i14 = i2 + 3;
        int i15 = bArr[i14] & 255;
        int i16 = bArr[i2 + 4] & 255;
        byte b4 = bArr[i2 + 5];
        int i17 = bArr[i2 + 6] & 255;
        byte b5 = bArr[i2 + 7];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i13 = bArr[i14] & 255;
            i15 = bArr[i12] & 255;
        }
        if (i13 == 16) {
            st.z0(27, -2);
        } else if (i13 == 80) {
            st.z0(27, -3);
        } else {
            st.z0(27, i13);
        }
        if (i15 == 16) {
            st.z0(28, -2);
        } else if (i15 == 80) {
            st.z0(28, -3);
        } else {
            st.z0(28, i15);
        }
        switch ((i16 >> 4) & 15) {
            case 0:
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 1;
                break;
            case 1:
                i7 = 0;
                i4 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 2:
                i7 = 0;
                i4 = 0;
                i5 = 1;
                i6 = i5;
                break;
            case 3:
                i7 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 1;
                break;
            case 4:
                i7 = 0;
                i5 = 0;
                i4 = 1;
                i6 = 1;
                break;
            case 5:
                i7 = 0;
                i6 = 0;
                i4 = 1;
                i5 = 1;
                break;
            case 6:
                i7 = 0;
                i5 = 0;
                i6 = 0;
                i4 = 1;
                break;
            case 7:
                i7 = 0;
                i4 = 1;
                i5 = i4;
                i6 = i5;
                break;
            default:
                i7 = 0;
                i4 = 0;
                i5 = i4;
                i6 = i5;
                break;
        }
        st.z0(49, i7);
        st.z0(18, i4);
        st.z0(19, i5);
        st.z0(20, i6);
        st.z0(21, (i16 >> 0) & 15);
        st.z0(15, (i17 >> 7) & 1);
        st.z0(65, (i17 >> 6) & 1);
        st.z0(16, (i17 >> 5) & 1);
        st.z0(53, (i17 >> 4) & 1);
        st.z0(12, (i17 >> 3) & 1);
        st.z0(14, (i17 >> 2) & 1);
        st.z0(11, (i17 >> 1) & 1);
        st.z0(13, (i17 >> 0) & 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 111) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
