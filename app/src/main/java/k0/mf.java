package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class mf extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7980b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7983e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7981c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7982d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 6}, new int[]{22, 29}, new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 4}, new int[]{132, 3}, new int[]{133, 67}, new int[]{134, 68}, new int[]{135, 0}, new int[]{136, 2}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7984f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f7985g = {new int[]{1, 0}, new int[]{2, 7}, new int[]{3, 8}, new int[]{4, 75}, new int[]{5, 74}, new int[]{6, 2}, new int[]{7, 22}, new int[]{8, 3}, new int[]{9, 4}, new int[]{16, 3}, new int[]{17, 4}, new int[]{18, 64}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8835l = 1;
        otVar.f8838o = 0;
        otVar.f8825b = 1;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 17) {
            int i7 = i2 + 3;
            if (bArr[i7] != 1 || App.c().getResources().getConfiguration().orientation == 1) {
                return;
            }
            int i8 = i2 + 2;
            if (bArr[i8] == 7 || bArr[i8] == 16 || bArr[i8] == 17) {
                return;
            }
            byte b3 = bArr[i8];
            byte b4 = bArr[i7];
            this.f7984f = 255 & b3;
            int i9 = 0;
            while (true) {
                iArr = this.f7985g;
                if (i9 >= iArr.length) {
                    break;
                }
                int i10 = this.f7984f;
                if (i10 == iArr[i9][0]) {
                    if (i10 == 0) {
                        break;
                    }
                    this.f7983e = i9;
                    break;
                }
                i9++;
            }
            if (i9 < iArr.length) {
                l0.b0.l0(iArr[i9][1], 0);
                l0.b0.l0(this.f7985g[i9][1], 1);
                return;
            }
            return;
        }
        if (b2 == 18) {
            st.z0(117, bArr[i2 + 2] & 255);
            st.z0(118, bArr[i2 + 3] & 255);
            st.z0(119, bArr[i2 + 4] & 255);
            st.z0(120, bArr[i2 + 5] & 255);
            st.z0(121, bArr[i2 + 6] & 255);
            st.z0(122, bArr[i2 + 7] & 255);
            return;
        }
        if (b2 == 28) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            byte b9 = bArr[i2 + 6];
            byte b10 = bArr[i2 + 7];
            byte b11 = bArr[i2 + 8];
            byte b12 = bArr[i2 + 9];
            if (b5 == 2 || b5 == 17) {
                st.z0(107, b7 & 255);
                st.z0(108, b8 & 255);
                st.z0(109, b9 & 255);
                st.z0(110, (b10 >> 0) & 1);
                st.z0(111, (b10 >> 1) & 1);
                st.z0(123, (b10 >> 2) & 1);
                st.z0(114, b11 & 255);
                st.z0(115, b12 & 255);
                return;
            }
            return;
        }
        if (b2 == 32) {
            byte b13 = bArr[i2 + 2];
            byte b14 = bArr[i2 + 3];
            this.f7981c = b13 & 255;
            int i11 = 0;
            while (true) {
                iArr2 = this.f7982d;
                if (i11 >= iArr2.length) {
                    break;
                }
                int i12 = this.f7981c;
                if (i12 == iArr2[i11][0]) {
                    if (i12 == 0) {
                        break;
                    }
                    this.f7980b = i11;
                    break;
                }
                i11++;
            }
            int i13 = b14 & 255;
            if (i13 == 1) {
                if (i11 < iArr2.length) {
                    l0.b0.l0(iArr2[i11][1], 0);
                    return;
                }
                return;
            } else {
                if (i13 == 0) {
                    int i14 = this.f7980b;
                    if (i14 < iArr2.length) {
                        i4 = 255;
                        if (i14 != 255) {
                            l0.b0.l0(iArr2[i14][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f7980b = i4;
                    return;
                }
                return;
            }
        }
        if (b2 != 40) {
            if (b2 == 106) {
                int i15 = i2 + 2;
                st.z0(125, (bArr[i15] >> 0) & 1);
                st.z0(126, (bArr[i15] >> 1) & 1);
                return;
            } else if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (b2 != 49) {
                    return;
                }
                byte b15 = bArr[i2 + 2];
                byte b16 = bArr[i2 + 3];
                byte b17 = bArr[i2 + 4];
                st.z0(124, bArr[i2 + 5] & 255);
                return;
            }
        }
        byte b18 = bArr[i2 + 2];
        byte b19 = bArr[i2 + 3];
        int i16 = i2 + 4;
        byte b20 = bArr[i16];
        int i17 = i2 + 5;
        byte b21 = bArr[i17];
        byte b22 = bArr[i2 + 6];
        st.z0(10, (b18 >> 7) & 1);
        st.z0(11, (b18 >> 6) & 1);
        st.z0(12, (b18 >> 5) & 1);
        st.z0(13, (b18 >> 4) & 1);
        st.z0(14, (b18 >> 2) & 1);
        st.z0(15, (b18 >> 1) & 1);
        st.z0(38, (b18 >> 0) & 1);
        st.z0(18, (b19 >> 7) & 1);
        st.z0(19, (b19 >> 6) & 1);
        int i18 = b19 >> 5;
        st.z0(20, i18 & 1);
        st.z0(77, 7 & i18);
        st.z0(65, (b22 >> 7) & 1);
        st.z0(16, (b22 >> 6) & 1);
        st.z0(67, (b22 >> 2) & 1);
        st.z0(56, (b22 >> 1) & 1);
        st.z0(21, b19 & DhcpPacket.DHCP_DOMAIN_NAME);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i6 = b20;
            i5 = b21;
            i6 = bArr[i17] & 255;
            i5 = bArr[i16] & 255;
        }
        i6 = b20;
        i5 = b21;
        int i19 = i6 & 255;
        if (i6 == 0) {
            st.z0(27, -2);
        } else if (i6 == 31) {
            st.z0(27, -3);
        } else {
            st.z0(27, i19);
        }
        int i20 = i5 & 255;
        if (i5 == 0) {
            st.z0(28, -2);
        } else if (i5 == 31) {
            st.z0(28, -3);
        } else {
            st.z0(28, i20);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 127) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 113, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 116, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 138, 2, iArr[0], iArr[1]);
        } else if (i2 == 4) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 5) {
                return;
            }
            z.k.s(227, 139, 2, iArr[0], iArr[1]);
        }
    }
}
