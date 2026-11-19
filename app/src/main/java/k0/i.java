package k0;

import android.net.dhcp.DhcpPacket;

/* JADX INFO: loaded from: classes2.dex */
public class i extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6277c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6278d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{10, 5}, new int[]{13, 32}, new int[]{14, 33}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f6279e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f6280f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            byte b2 = (byte) (iVar.f6279e + 1);
            iVar.f6279e = b2;
            if (b2 > 5) {
                l0.b0.o0(iVar.f6280f);
                i.this.f6279e = (byte) 0;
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
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        byte b3 = bArr[i2 + 1];
        if (b3 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 114) {
            if (pt.a()) {
                this.f6277c = bArr[i2 + 4] & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f6278d;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f6277c;
                    if (i5 == iArr[i4][0]) {
                        if (i5 == 0) {
                            break;
                        }
                        this.f6276b = i4;
                        break;
                    }
                    i4++;
                }
                if (this.f6277c != 0) {
                    if (i4 >= iArr.length || (b2 = this.f6279e) != 0) {
                        return;
                    }
                    this.f6279e = (byte) (b2 + 1);
                    l0.b0.l0(iArr[i4][1], 0);
                    l0.b0.a(this.f6280f);
                    return;
                }
                int i6 = this.f6276b;
                if (i6 < iArr.length && i6 != 255) {
                    l0.b0.l0(iArr[i6][1], 1);
                    l0.b0.o0(this.f6280f);
                    this.f6279e = (byte) 0;
                }
                this.f6276b = 255;
                return;
            }
            return;
        }
        if (b3 != 115) {
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        st.z0(10, (b4 >> 6) & 1);
        int i7 = (b4 >> 4) & 3;
        if (i7 == 3) {
            st.z0(12, 2);
        } else {
            int[] iArr2 = new int[1];
            iArr2[0] = i7 == 0 ? 0 : 1;
            st.z0(12, iArr2);
        }
        st.z0(13, (b4 >> 3) & 1);
        st.z0(11, (b5 >> 6) & 3);
        st.z0(16, (b5 >> 5) & 1);
        st.z0(65, (b5 >> 4) & 1);
        int i8 = i2 + 4;
        byte b6 = bArr[i8];
        if (b6 == -1) {
            st.z0(27, -3);
        } else if (b6 == 0) {
            st.z0(27, -1);
        } else if (b6 != 1) {
            st.z0(27, ((bArr[i8] & 127) * 10) + (((bArr[i8] >> 7) & 1) * 5));
        } else {
            st.z0(27, -2);
        }
        byte b7 = bArr[i2 + 6];
        st.z0(20, (b7 >> 6) & 1);
        st.z0(19, (b7 >> 5) & 1);
        st.z0(18, (b7 >> 4) & 1);
        st.z0(21, b7 & DhcpPacket.DHCP_DOMAIN_NAME);
        if (pt.a()) {
            int i9 = bArr[i2 + 8] & 127;
            int i10 = i9 >= 40 ? ((i9 - 40) * 10) + 1000 : 1000 - ((40 - i9) * 10);
            if (i10 > 600) {
                u0.d.A3(i10);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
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
