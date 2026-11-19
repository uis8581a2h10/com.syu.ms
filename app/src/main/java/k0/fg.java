package k0;

import android.net.dhcp.DhcpPacket;

/* JADX INFO: loaded from: classes2.dex */
public class fg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5248e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f5249f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{18, 67}, new int[]{19, 68}, new int[]{21, 2}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5250g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 0}, new int[]{4, 12}, new int[]{5, 11}, new int[]{6, 22}, new int[]{7, 24}, new int[]{8, 54}, new int[]{9, 55}, new int[]{10, 64}, new int[]{11, 1}, new int[]{12, 3}, new int[]{13, 4}, new int[]{14, 65}, new int[]{15, 66}, new int[]{16, 67}, new int[]{17, 68}, new int[]{18, 67}, new int[]{19, 68}, new int[]{20, 5}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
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
            this.f5246c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f5249f;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f5246c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f5245b = i4;
                    break;
                }
                i4++;
            }
            if ((b4 & 255) != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                int i6 = this.f5245b;
                if (i6 < iArr.length && i6 != 255) {
                    l0.b0.l0(iArr[i6][1], 1);
                }
                this.f5245b = 255;
                return;
            }
        }
        if (b2 == 2) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f5247d = b5 & 255;
            int i7 = 0;
            while (true) {
                iArr2 = this.f5250g;
                if (i7 >= iArr2.length) {
                    break;
                }
                int i8 = this.f5247d;
                if (i8 == iArr2[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f5248e = i7;
                    break;
                }
                i7++;
            }
            if ((b6 & 255) != 0) {
                if (i7 < iArr2.length) {
                    l0.b0.l0(iArr2[i7][1], 0);
                    return;
                }
                return;
            } else {
                int i9 = this.f5248e;
                if (i9 < iArr2.length && i9 != 255) {
                    l0.b0.l0(iArr2[i9][1], 1);
                }
                this.f5248e = 255;
                return;
            }
        }
        if (b2 != 3) {
            if (b2 != 113) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        byte b7 = bArr[i2 + 2];
        byte b8 = bArr[i2 + 3];
        byte b9 = bArr[i2 + 4];
        byte b10 = bArr[i2 + 5];
        st.z0(11, (b7 >> 6) & 1);
        st.z0(12, 3 & (b7 >> 2));
        st.z0(16, (b7 >> 1) & 1);
        st.z0(53, (b7 >> 0) & 1);
        st.z0(65, (b8 >> 5) & 1);
        st.z0(21, b8 & DhcpPacket.DHCP_DOMAIN_NAME);
        st.z0(18, (b9 >> 6) & 1);
        st.z0(19, (b9 >> 4) & 1);
        st.z0(20, (b9 >> 5) & 1);
        int i10 = b10 & 255;
        if (b10 == 1 || b10 == 0) {
            st.z0(27, -2);
        } else if (b10 == 29) {
            st.z0(27, -3);
        } else {
            st.z0(27, i10);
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
