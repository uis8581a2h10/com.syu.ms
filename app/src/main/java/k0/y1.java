package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class y1 extends nt {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f12360e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f12361f = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12363c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12364d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{11, -1}, new int[]{12, -1}, new int[]{13, 3}, new int[]{14, 4}};

    public static void a3(int i2) {
        f12360e = i2;
        boolean z2 = i2 == 1 || i2 == 2;
        if (f12361f != i2) {
            if (z2) {
                st.z0(1015, 1);
            } else {
                st.z0(1015, 0);
            }
        }
        f12361f = f12360e;
    }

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
        otVar.f8832i = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -79) {
            if (pt.a()) {
                a3(bArr[i2 + 2] & 255);
                return;
            }
            return;
        }
        if (b2 == 18) {
            byte b3 = bArr[i2 + 4];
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
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (b2 == 114) {
            if (pt.a()) {
                this.f12363c = bArr[i2 + 4] & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f12364d;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f12363c;
                    if (i5 == iArr[i4][0]) {
                        if (i5 == 0) {
                            break;
                        }
                        this.f12362b = i4;
                        break;
                    }
                    i4++;
                }
                if (this.f12363c == 0) {
                    int i6 = this.f12362b;
                    if (i6 < iArr.length && i6 != 255) {
                        l0.b0.l0(iArr[i6][1], 1);
                    }
                    this.f12362b = 255;
                } else if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                }
                st.l(bArr[i2 + 7], bArr[i2 + 6], false, 7800);
                return;
            }
            return;
        }
        if (b2 != 115) {
            return;
        }
        byte b4 = bArr[i2 + 2];
        st.z0(10, (b4 >> 6) & 1);
        st.z0(12, (b4 >> 4) & 3);
        st.z0(13, (b4 >> 3) & 1);
        byte b5 = bArr[i2 + 3];
        st.z0(11, 3 & (b5 >> 6));
        st.z0(16, (b5 >> 5) & 1);
        st.z0(65, (b5 >> 4) & 1);
        int i7 = i2 + 4;
        byte b6 = bArr[i7];
        int i8 = i2 + 5;
        byte b7 = bArr[i8];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b6 = bArr[i8];
            b7 = bArr[i7];
        }
        if (b6 == -1) {
            st.z0(27, -3);
        } else if (b6 == 0) {
            st.z0(27, -1);
        } else if (b6 != 1) {
            st.z0(27, (((b6 & 128) == 0 ? 0 : 1) * 5) + ((b6 & 127) * 10));
        } else {
            st.z0(27, -2);
        }
        if (b7 == -1) {
            st.z0(28, -3);
        } else if (b7 == 0) {
            st.z0(28, -1);
        } else if (b7 != 1) {
            st.z0(28, (((b7 & 128) == 0 ? 0 : 1) * 5) + ((b7 & 127) * 10));
        } else {
            st.z0(28, -2);
        }
        byte b8 = bArr[i2 + 6];
        st.z0(20, (b8 >> 6) & 1);
        st.z0(19, (b8 >> 5) & 1);
        st.z0(18, (b8 >> 4) & 1);
        st.z0(21, b8 & DhcpPacket.DHCP_DOMAIN_NAME);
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
        switch (i2) {
            case 0:
                b3(0);
                break;
            case 1:
                b3(1);
                break;
            case 2:
                b3(2);
                break;
            case 3:
                b3(3);
                break;
            case 4:
                b3(4);
                break;
            case 5:
                b3(5);
                break;
            case 6:
                b3(6);
                break;
            case 7:
                b3(7);
                break;
            case 8:
                b3(8);
                break;
            case 9:
                b3(9);
                break;
            case 10:
                b3(10);
                break;
            case 11:
                b3(11);
                break;
            case 12:
                b3(12);
                break;
            case 13:
                b3(13);
                break;
            case 14:
                b3(14);
                break;
            case 15:
                b3(15);
                break;
            case 16:
                b3(16);
                break;
            case 17:
                b3(17);
                break;
            case 18:
                b3(18);
                break;
            case 19:
                z.k.s(227, 2, 110, iArr[0], iArr[1]);
                break;
            case 20:
                z.k.s(227, 2, -45, iArr[0], 0);
                break;
        }
    }

    public final void b3(int i2) {
        z.k.s(227, 2, -45, (byte) i2, 0);
        z.k.s(227, 2, -45, 0, 0);
    }
}
