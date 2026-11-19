package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class hm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6161c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6162d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 1}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 46}, new int[]{17, 47}, new int[]{41, 30}, new int[]{42, 31}, new int[]{43, 32}, new int[]{44, 33}, new int[]{45, 34}, new int[]{46, 35}, new int[]{47, 29}, new int[]{48, 54}, new int[]{49, 24}, new int[]{50, 5}, new int[]{51, 18}, new int[]{52, 1}, new int[]{53, 6}, new int[]{70, 55}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f6163e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 131, 5, (byte) time.hour, (byte) time.minute, (byte) time.monthDay, (byte) (time.month + 1), (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN));
        }
    }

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
        otVar.f8831h = 0;
        st.A(this.f6163e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        boolean z2;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 3) {
            int i4 = ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255);
            if ((32768 & i4) != 0) {
                i4 = 65536 - i4;
                z2 = true;
            } else {
                z2 = false;
            }
            u0.d.A3(z2 ? 1000 - (i4 * 5) : (i4 * 5) + 1000);
            st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(100, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(101, (65280 & (bArr[i2 + 8] << 8)) | (255 & bArr[i2 + 9]));
        }
        if (b2 == 4) {
            st.z0(102, bArr[i2 + 2] & 255);
            st.z0(103, bArr[i2 + 3] & 255);
            st.z0(104, bArr[i2 + 4] & 255);
            st.z0(105, bArr[i2 + 5] & 255);
            st.z0(106, bArr[i2 + 6] & 255);
            st.z0(115, bArr[i2 + 7] & 255);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 5400);
            return;
        }
        if (b2 == 64) {
            st.z0(107, bArr[i2 + 2] & 255);
            st.z0(108, bArr[i2 + 3] & 255);
            st.z0(109, bArr[i2 + 4] & 255);
            st.z0(110, bArr[i2 + 5] & 255);
            st.z0(111, bArr[i2 + 6] & 255);
            st.z0(112, bArr[i2 + 7] & 255);
            st.z0(113, bArr[i2 + 8] & 255);
            st.z0(114, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i5 = i2 + 3;
            l0.c0.a((bArr[i5] >> 3) & 1, (bArr[i5] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i5] & 255}, null, null);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f6161c = b3 & 255;
                int i6 = 0;
                while (true) {
                    iArr = this.f6162d;
                    if (i6 < iArr.length) {
                        int i7 = this.f6161c;
                        if (i7 != iArr[i6][0]) {
                            i6++;
                        } else if (i7 != 0) {
                            this.f6160b = i6;
                        }
                    }
                }
                int i8 = this.f6161c;
                if (i8 == 41) {
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                } else if (i8 != 42) {
                    int i10 = b4 & 255;
                    if (i10 == 1) {
                        if (i6 < iArr.length) {
                            l0.b0.l0(iArr[i6][1], 0);
                        }
                    } else if (i10 == 0) {
                        int i11 = this.f6160b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f6160b = 255;
                    }
                } else {
                    for (int i12 = 0; i12 < (b4 & 255); i12++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                }
                break;
            case 33:
                int i13 = i2 + 2;
                st.z0(10, (bArr[i13] >> 7) & 1);
                st.z0(11, (bArr[i13] >> 6) & 1);
                st.z0(12, (bArr[i13] >> 5) & 1);
                st.z0(53, (bArr[i13] >> 4) & 1);
                st.z0(13, (bArr[i13] >> 3) & 1);
                st.z0(14, (bArr[i13] >> 2) & 1);
                st.z0(65, (bArr[i13] >> 1) & 1);
                int i14 = i2 + 3;
                st.z0(18, (bArr[i14] >> 7) & 1);
                st.z0(19, (bArr[i14] >> 6) & 1);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(21, bArr[i14] & DhcpPacket.DHCP_DOMAIN_NAME);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    int i15 = i2 + 5;
                    if ((bArr[i15] & 255) == 0) {
                        st.z0(28, -2);
                    } else if ((bArr[i15] & 255) == 31) {
                        st.z0(28, -3);
                    } else {
                        st.z0(28, bArr[i15] & 255);
                    }
                    int i16 = i2 + 6;
                    if ((bArr[i16] & 255) == 0) {
                        st.z0(27, -2);
                    } else if ((bArr[i16] & 255) == 31) {
                        st.z0(27, -3);
                    } else {
                        st.z0(27, bArr[i16] & 255);
                    }
                } else {
                    int i17 = i2 + 5;
                    if ((bArr[i17] & 255) == 0) {
                        st.z0(27, -2);
                    } else if ((bArr[i17] & 255) == 31) {
                        st.z0(27, -3);
                    } else {
                        st.z0(27, bArr[i17] & 255);
                    }
                    int i18 = i2 + 6;
                    if ((bArr[i18] & 255) == 0) {
                        st.z0(28, -2);
                    } else if ((bArr[i18] & 255) == 31) {
                        st.z0(28, -3);
                    } else {
                        st.z0(28, bArr[i18] & 255);
                    }
                }
                int i19 = i2 + 7;
                st.z0(29, (bArr[i19] >> 4) & 7);
                st.z0(30, (bArr[i19] >> 0) & 7);
                break;
            case 34:
                u0.d.R2(l0.c0.u1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.u1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.u1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.u1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i20 = i2 + 2;
                int i21 = bArr[i20] & 255;
                int i22 = i2 + 3;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 4;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 5;
                int i27 = bArr[i26] & 255;
                if (i21 == 0 && i23 == 0 && i25 == 0 && i27 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i21 || l0.c0.f13058h != i23 || l0.c0.f13059i != i25 || l0.c0.f13060j != i27) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i21;
                l0.c0.f13058h = i23;
                l0.c0.f13059i = i25;
                l0.c0.f13060j = i27;
                u0.d.D2(l0.c0.u1(bArr[i20] & 255));
                u0.d.E2(l0.c0.u1(bArr[i22] & 255));
                u0.d.F2(l0.c0.u1(bArr[i24] & 255));
                u0.d.G2(l0.c0.u1(bArr[i26] & 255));
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if ((b5 & 1) == 1) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b5 >> 7) & 1);
                        st.z0(2, (b5 >> 6) & 1);
                    } else {
                        st.z0(1, (b5 >> 6) & 1);
                        st.z0(2, (b5 >> 7) & 1);
                    }
                    st.z0(3, (b5 >> 4) & 1);
                    st.z0(4, (b5 >> 5) & 1);
                    st.z0(5, (b5 >> 3) & 1);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f6163e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 116) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 192, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 130, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
        }
    }
}
