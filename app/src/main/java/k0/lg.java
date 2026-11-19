package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class lg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f7565b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f7566c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Runnable f7567d = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(lg.this.f7567d);
            lg.this.f7565b = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lg lgVar = lg.this;
            byte b2 = (byte) (lgVar.f7565b - 1);
            lgVar.f7565b = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, 1);
                z.k.s(227, 131, 2, 0, 1);
            } else {
                l0.b0.p0(lgVar.f7567d);
                lg.this.f7565b = (byte) 5;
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
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f7566c, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 5) {
            if (b2 == 9) {
                st.m(bArr[i2 + 2], 0, 128, true, 127);
                return;
            }
            if (b2 != 10) {
                return;
            }
            byte b3 = bArr[i2 + 3];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            } else {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            }
            st.z0(3, (b3 >> 5) & 1);
            st.z0(4, (b3 >> 4) & 1);
            st.z0(5, (b3 >> 3) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        byte b6 = bArr[i2 + 4];
        int i4 = i2 + 5;
        byte b7 = bArr[i4];
        int i5 = i2 + 6;
        byte b8 = bArr[i5];
        st.z0(10, (b4 >> 7) & 1);
        st.z0(11, (b4 >> 6) & 1);
        st.z0(13, (b4 >> 4) & 1);
        int i6 = b4 >> 2;
        st.z0(12, i6 & 3);
        st.z0(16, i6 & 1);
        st.z0(65, (b4 >> 1) & 1);
        st.z0(14, 3 & (b5 >> 6));
        st.z0(21, b5 & DhcpPacket.DHCP_DOMAIN_NAME);
        st.z0(18, (b6 >> 6) & 1);
        st.z0(19, (b6 >> 4) & 1);
        st.z0(20, (b6 >> 5) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b7 = bArr[i5];
            b8 = bArr[i4];
        }
        if (b7 < 36) {
            st.z0(27, -2);
        } else if (b7 > 64) {
            st.z0(27, -3);
        } else {
            st.z0(27, b7);
        }
        if (b8 < 36) {
            st.z0(28, -2);
        } else if (b8 > 64) {
            st.z0(28, -3);
        } else {
            st.z0(28, b8);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7566c);
        l0.b0.p0(this.f7567d);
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
