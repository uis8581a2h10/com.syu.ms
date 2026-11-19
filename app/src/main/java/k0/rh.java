package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class rh extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f9848b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f9849c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f9850d = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(rh.this.f9850d);
            rh.this.f9848b = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rh rhVar = rh.this;
            byte b2 = (byte) (rhVar.f9848b - 1);
            rhVar.f9848b = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, 1);
                z.k.s(227, 131, 2, 2, 0);
            } else {
                l0.b0.p0(rhVar.f9850d);
                rh.this.f9848b = (byte) 5;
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
        u0.c.f17381m.a(this.f9849c, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 2) {
            if (b2 != 125) {
                if (b2 != 127) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if ((bArr[i2 + 2] & 255) != 1) {
                    return;
                }
                int i4 = i2 + 3;
                l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                return;
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        int i5 = i2 + 4;
        byte b5 = bArr[i5];
        int i6 = i2 + 5;
        byte b6 = bArr[i6];
        byte b7 = bArr[i2 + 7];
        st.z0(10, (b3 >> 7) & 1);
        st.z0(11, (b3 >> 6) & 1);
        st.z0(13, (b3 >> 3) & 1);
        st.z0(65, (b3 >> 1) & 1);
        st.z0(18, (b4 >> 7) & 1);
        st.z0(19, (b4 >> 6) & 1);
        st.z0(20, (b4 >> 5) & 1);
        st.z0(21, b4 & DhcpPacket.DHCP_DOMAIN_NAME);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b5 = bArr[i6];
            b6 = bArr[i5];
        }
        int i7 = b5 & 255;
        if (b5 == -2) {
            st.z0(27, -2);
        } else if (b5 == -1) {
            st.z0(27, -3);
        } else if (b5 == 127) {
            st.z0(27, -1);
        } else {
            st.z0(27, i7);
        }
        int i8 = b6 & 255;
        if (b6 == -2) {
            st.z0(28, -2);
        } else if (b6 == -1) {
            st.z0(28, -3);
        } else if (b6 == 127) {
            st.z0(28, -1);
        } else {
            st.z0(28, i8);
        }
        int i9 = b7 >= 80 ? ((b7 * 5) + 1000) - 400 : 1000 - (400 - (b7 * 5));
        if (i9 > 600) {
            u0.d.A3(i9);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f9849c);
        l0.b0.p0(this.f9850d);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
