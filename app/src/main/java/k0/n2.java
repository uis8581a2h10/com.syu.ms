package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class n2 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8230c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8231d = {new int[]{16, 2}, new int[]{17, 67}, new int[]{18, 68}, new int[]{19, 7}, new int[]{20, 8}, new int[]{21, 12}, new int[]{22, 18}, new int[]{23, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f8232e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8233f = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.c();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.e0.k();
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
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        if (pt.a()) {
            st.A(this.f8232e);
            y0.g.f18089d.a(this.f8233f, 1);
            y0.g.f18090e.a(this.f8233f, 1);
            w0.e.f17810a.a(this.f8232e, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 1) {
            if (pt.a()) {
                l0.f0.c(bArr[i2 + 2]);
                return;
            }
            return;
        }
        if (b2 == 2) {
            if (pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                this.f8230c = i4;
                int i5 = 0;
                while (true) {
                    iArr = this.f8231d;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f8230c;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f8229b = i5;
                        break;
                    }
                    i5++;
                }
                if (i4 != 0) {
                    if (i5 < iArr.length) {
                        l0.b0.l0(iArr[i5][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i7 = this.f8229b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f8229b = 255;
                    return;
                }
            }
            return;
        }
        if (b2 != 3) {
            if (b2 == 4 && pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                u0.d.R2(l0.e0.n(((b4 & 192) >> 6) & 255, 1));
                int i8 = ((b4 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255;
                u0.d.S2(l0.e0.n(i8, 2));
                u0.d.T2(l0.e0.n(i8, 2));
                u0.d.U2(l0.e0.n(b4 & 3 & 255, 1));
                u0.d.D2(l0.e0.n(((b3 & 192) >> 6) & 255, 1));
                int i9 = ((b3 & DhcpPacket.DHCP_HOST_NAME) >> 2) & 255;
                u0.d.E2(l0.e0.n(i9, 1));
                u0.d.F2(l0.e0.n(i9, 1));
                u0.d.G2(l0.e0.n(b3 & 3 & 255, 1));
                return;
            }
            return;
        }
        int i10 = i2 + 2;
        int i11 = bArr[i10] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i11 = bArr[i2 + 3] & 255;
        }
        if (i11 > 0 && i11 < 30) {
            st.z0(27, (i11 * 5) + 170);
        } else if (i11 == 0) {
            st.z0(27, -2);
        } else if (i11 != 30) {
            st.z0(27, -1);
        } else {
            st.z0(27, -3);
        }
        int i12 = (SystemProperties.getBoolean("persist.fyt.reversetemp", false) ? bArr[i10] : bArr[i2 + 3]) & 255;
        if (i12 > 0 && i12 < 30) {
            st.z0(28, (i12 * 5) + 170);
        } else if (i12 == 0) {
            st.z0(28, -2);
        } else if (i12 != 30) {
            st.z0(28, -1);
        } else {
            st.z0(28, -3);
        }
        st.z0(21, 255 & bArr[i2 + 4]);
        byte b5 = bArr[i2 + 5];
        st.z0(12, (b5 >> 7) & 1);
        st.z0(65, (b5 >> 6) & 1);
        st.z0(16, (b5 >> 5) & 1);
        st.z0(20, (b5 >> 4) & 1);
        st.z0(19, (b5 >> 3) & 1);
        st.z0(13, (b5 >> 2) & 1);
        st.z0(14, (b5 >> 1) & 1);
        st.z0(11, (b5 >> 0) & 1);
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            st.r0(this.f8232e);
            y0.g.f18089d.d(this.f8233f);
            y0.g.f18090e.d(this.f8233f);
            w0.e.f17810a.d(this.f8232e);
        }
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
