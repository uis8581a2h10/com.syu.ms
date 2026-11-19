package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class op extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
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
        }
        if (b2 == 125) {
            int i7 = bArr[i2 + 2] & 255;
            if (i7 != 1) {
                if (i7 != 3) {
                    return;
                }
                int i8 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i8);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i8}, null, null);
                return;
            }
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i9 = i2 + 3;
                l0.c0.b((bArr[i9] >> 3) & 1, (bArr[i9] >> 4) & 1, 0);
                return;
            } else {
                int i10 = i2 + 3;
                l0.c0.a((bArr[i10] >> 3) & 1, (bArr[i10] >> 4) & 1, 0);
                return;
            }
        }
        switch (b2) {
            case 39:
                st.z0(98, bArr[i2 + 2] & 255);
                break;
            case 40:
                int i11 = i2 + 2;
                st.z0(10, (bArr[i11] >> 7) & 1);
                st.z0(11, (bArr[i11] >> 6) & 1);
                st.z0(12, (bArr[i11] >> 5) & 1);
                st.z0(13, (bArr[i11] >> 4) & 1);
                st.z0(53, (bArr[i11] >> 2) & 1);
                st.z0(15, (bArr[i11] >> 1) & 1);
                int i12 = i2 + 3;
                int i13 = (bArr[i12] >> 4) & 15;
                if (i13 != 1) {
                    if (i13 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i13 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i13 != 4) {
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
                st.z0(21, (bArr[i12] >> 0) & 15);
                int i14 = i2 + 4;
                int i15 = bArr[i14] & 255;
                if (i15 == 0) {
                    st.z0(27, -2);
                } else if (i15 == 30) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, bArr[i14] & 255);
                }
                int i16 = bArr[i2 + 5] & 255;
                if (i16 == 0 || i16 == 255 || i16 == 254) {
                    u0.d.B3(0);
                } else {
                    u0.d.B3((i16 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                }
                break;
            case 41:
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 7799);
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
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -32, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 117, 2, iArr[0], iArr[1]);
        }
    }
}
