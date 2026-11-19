package k0;

import android.content.ComponentName;
import android.content.Intent;
import android.hardware.Camera;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class cc extends nt {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4021d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4026i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4019b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4022e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f4023f = {new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 4}, new int[]{132, 3}, new int[]{133, 2}, new int[]{134, 13}, new int[]{135, 12}, new int[]{1, 25}, new int[]{2, 3}, new int[]{3, 4}, new int[]{5, 38}, new int[]{6, 6}, new int[]{7, 21}, new int[]{8, 22}, new int[]{9, 12}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 11}, new int[]{17, 11}, new int[]{18, 1}, new int[]{19, 56}, new int[]{20, 2}, new int[]{21, 39}, new int[]{22, 5}, new int[]{23, 7}, new int[]{24, 8}, new int[]{25, 33}, new int[]{26, 32}, new int[]{27, 16}, new int[]{28, 33}, new int[]{29, 32}, new int[]{52, 33}, new int[]{53, 32}, new int[]{64, 53}, new int[]{80, 5}, new int[]{81, 2}, new int[]{82, 36}, new int[]{83, 5}, new int[]{84, 2}, new int[]{85, 1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f4024g = {new int[]{129, 7}, new int[]{130, 8}, new int[]{131, 27}, new int[]{132, 28}, new int[]{133, 2}, new int[]{134, 13}, new int[]{135, 12}, new int[]{1, 41}, new int[]{2, 12}, new int[]{3, 6}, new int[]{5, 24}, new int[]{6, 4}, new int[]{7, 0}, new int[]{9, 1}, new int[]{10, 42}, new int[]{11, 43}, new int[]{12, 44}, new int[]{13, 45}, new int[]{16, 39}, new int[]{17, 11}, new int[]{20, 38}, new int[]{21, 40}, new int[]{22, 3}, new int[]{27, 36}, new int[]{54, 22}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f4025h = {new int[]{129, 33}, new int[]{130, 32}, new int[]{131, 4}, new int[]{132, 3}, new int[]{133, 13}, new int[]{134, 18}, new int[]{135, 26}, new int[]{1, 4}, new int[]{2, 44}, new int[]{3, 43}, new int[]{4, 42}, new int[]{5, 0}, new int[]{6, 1}, new int[]{7, 39}, new int[]{7, 40}, new int[]{9, 41}, new int[]{10, 3}, new int[]{12, 6}, new int[]{13, 38}, new int[]{14, 11}, new int[]{15, 11}, new int[]{18, 13}, new int[]{19, 36}, new int[]{20, 24}, new int[]{21, 12}, new int[]{22, 45}, new int[]{23, 33}, new int[]{24, 32}, new int[]{25, 27}, new int[]{52, 27}, new int[]{26, 28}, new int[]{53, 28}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4027j = false;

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
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8838o = 1;
        b3();
    }

    /* JADX WARN: Code duplicated, block: B:216:0x088c  */
    /* JADX WARN: Code duplicated, block: B:230:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:295:0x0a07  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2 = bArr[i2];
        if (b2 != 1) {
            if (b2 == 2) {
                int i9 = i2 + 2;
                int i10 = bArr[i9] & 255;
                int i11 = i2 + 3;
                if ((bArr[i11] & 255) == 1 && i10 == 4) {
                    o1.u.v();
                }
                if (pt.a()) {
                    byte b3 = bArr[i9];
                    byte b4 = bArr[i11];
                    this.f4022e = b3 & 255;
                    int i12 = 0;
                    while (true) {
                        iArr2 = this.f4023f;
                        if (i12 >= iArr2.length) {
                            break;
                        }
                        int i13 = this.f4022e;
                        if (i13 == iArr2[i12][0]) {
                            if (i13 == 0) {
                                break;
                            }
                            this.f4021d = i12;
                            break;
                        }
                        i12++;
                    }
                    if ((b4 & 255) != 0) {
                        if (i12 < iArr2.length) {
                            l0.b0.l0(iArr2[i12][1], 0);
                        }
                    } else if (i12 <= iArr2.length) {
                        l0.b0.l0(iArr2[this.f4021d][1], 1);
                    }
                }
            } else if (b2 == 3) {
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                int i14 = i2 + 4;
                byte b7 = bArr[i14];
                int i15 = i2 + 5;
                byte b8 = bArr[i15];
                byte b9 = bArr[i2 + 6];
                st.z0(10, (b5 >> 7) & 1);
                st.z0(11, (b5 >> 6) & 1);
                int[] iArr3 = new int[1];
                iArr3[0] = ((b5 >> 5) & 1) == 0 ? 1 : 0;
                st.z0(12, iArr3);
                st.z0(16, (b5 >> 4) & 1);
                st.z0(54, (b5 >> 3) & 1);
                int i16 = (b6 >> 4) & 1;
                if (i16 == 0) {
                    st.z0(21, b5 & 7);
                } else if (i16 == 1) {
                    st.z0(21, 8);
                }
                st.z0(52, (b6 >> 6) & 1);
                st.z0(62, (b6 >> 5) & 1);
                switch (b6 & DhcpPacket.DHCP_DOMAIN_NAME & 255) {
                    case 1:
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 1;
                        break;
                    case 2:
                        i8 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i4 = 1;
                        break;
                    case 3:
                        i8 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 1;
                        break;
                    case 4:
                        i8 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 1;
                        i7 = i6;
                        break;
                    case 5:
                        i8 = 0;
                        i4 = 0;
                        i5 = 0;
                        i7 = 0;
                        i6 = 1;
                        break;
                    case 6:
                        i8 = 0;
                        i4 = 0;
                        i7 = 0;
                        i5 = 1;
                        i6 = 1;
                        break;
                    case 7:
                        i8 = 0;
                        i4 = 0;
                        i6 = 0;
                        i7 = 0;
                        i5 = 1;
                        break;
                    case 8:
                        i8 = 0;
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                        i7 = 1;
                        break;
                    case 9:
                        i8 = 0;
                        i4 = 0;
                        i5 = 1;
                        i6 = i5;
                        i7 = i6;
                        break;
                    default:
                        i8 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = i5;
                        i7 = i6;
                        break;
                }
                st.z0(49, i8);
                st.z0(15, i4);
                st.z0(18, i5);
                st.z0(19, i6);
                st.z0(20, i7);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b7 = bArr[i15];
                    b8 = bArr[i14];
                }
                int i17 = 255;
                int i18 = b7 & 255;
                if (i18 == 0) {
                    st.z0(27, i18);
                    i17 = 255;
                } else if (i18 != 255) {
                    switch (i18) {
                        case 29:
                            st.z0(27, 160);
                            break;
                        case 30:
                            st.z0(27, i18);
                            break;
                        case 31:
                            st.z0(27, 165);
                            break;
                        case 32:
                            st.z0(27, 150);
                            break;
                        case 33:
                            st.z0(27, 155);
                            break;
                        case 34:
                            st.z0(27, 310);
                            break;
                        default:
                            if (i18 >= 1 && i18 <= 28) {
                                st.z0(27, (i18 * 5) + 165);
                            }
                            break;
                    }
                    i17 = 255;
                }
                int i19 = b8 & 255;
                if (i19 == 0) {
                    st.z0(28, i19);
                } else if (i19 != i17) {
                    switch (i19) {
                        case 29:
                            st.z0(28, 160);
                            break;
                        case 30:
                            st.z0(28, i19);
                            break;
                        case 31:
                            st.z0(28, 165);
                            break;
                        case 32:
                            st.z0(28, 150);
                            break;
                        case 33:
                            st.z0(28, 155);
                            break;
                        case 34:
                            st.z0(28, 310);
                            break;
                        default:
                            if (i19 >= 1 && i19 <= 28) {
                                st.z0(28, (i19 * 5) + 165);
                            }
                            break;
                    }
                }
                st.z0(29, (b9 >> 4) & 15);
                st.z0(30, b9 & DhcpPacket.DHCP_DOMAIN_NAME);
                if (pt.a()) {
                    byte b10 = bArr[i2 + 7];
                    u0.d.A3((b10 & 128) > 0 ? 1000 - ((((~(b10 & 255)) + 1) & 255) * 10) : ((b10 & 255) * 10) + 1000);
                }
                st.z0(13, (bArr[i2 + 8] >> 0) & 1);
            } else if (b2 == 5) {
                byte b11 = bArr[i2 + 2];
                byte b12 = bArr[i2 + 3];
                st.z0(97, (b11 >> 6) & 3);
                st.z0(98, (b11 >> 4) & 3);
                st.z0(99, (b11 >> 2) & 3);
                st.z0(100, (b11 >> 1) & 1);
                st.z0(101, b11 & 1);
                st.z0(102, (b12 >> 3) & 1);
                st.z0(103, b12 & 3);
            } else if (b2 == 6) {
                byte b13 = bArr[i2 + 2];
                byte b14 = bArr[i2 + 3];
                st.z0(104, (b13 >> 7) & 1);
                st.z0(105, (b13 >> 5) & 3);
                st.z0(106, (b13 >> 4) & 1);
                st.z0(107, (b13 >> 3) & 1);
                st.z0(108, (b13 >> 1) & 3);
                st.z0(109, b13 & 1);
                st.z0(110, (b14 >> 7) & 1);
                st.z0(111, (b14 >> 5) & 3);
                st.z0(112, (b14 >> 4) & 1);
                st.z0(113, (b14 >> 3) & 1);
                st.z0(114, b14 & 1);
            } else if (b2 == 13) {
                st.z0(131, bArr[i2 + 2]);
            } else if (b2 == 26) {
                byte b15 = bArr[i2 + 2];
                byte b16 = bArr[i2 + 3];
                int i20 = b15 & 255;
                if (i20 == 0) {
                    st.z0(154, b16 & 1);
                    st.z0(155, (b16 >> 1) & 1);
                    st.z0(156, (b16 >> 2) & 1);
                    st.z0(157, (b16 >> 3) & 1);
                    st.z0(158, (b16 >> 4) & 1);
                    st.z0(159, (b16 >> 5) & 1);
                    st.z0(160, (b16 >> 6) & 1);
                    st.z0(161, (b16 >> 7) & 1);
                } else if (i20 == 1) {
                    st.z0(162, (b16 & 1) == 0 ? 0 : 1);
                    st.z0(163, ((b16 >> 1) & 1) == 0 ? 0 : 1);
                    st.z0(186, ((b16 >> 2) & 1) == 0 ? 0 : 1);
                } else if (i20 == 2) {
                    st.z0(164, (b16 & 1) == 0 ? 0 : 1);
                    st.z0(165, ((b16 >> 1) & 1) == 0 ? 0 : 1);
                    st.z0(166, ((b16 >> 2) & 1) == 0 ? 0 : 1);
                    st.z0(167, ((b16 >> 3) & 1) == 0 ? 0 : 1);
                    st.z0(168, ((b16 >> 4) & 1) == 0 ? 0 : 1);
                    st.z0(169, ((b16 >> 5) & 1) == 0 ? 0 : 1);
                    st.z0(170, ((b16 >> 6) & 1) == 0 ? 0 : 1);
                } else if (i20 == 3) {
                    st.z0(171, (b16 & 1) == 0 ? 0 : 1);
                    st.z0(172, ((b16 >> 1) & 1) == 0 ? 0 : 1);
                } else if (i20 == 4) {
                    st.z0(173, (b16 & 1) == 0 ? 0 : 1);
                    st.z0(174, ((b16 >> 1) & 1) == 0 ? 0 : 1);
                    st.z0(175, ((b16 >> 2) & 1) == 0 ? 0 : 1);
                    st.z0(172, ((b16 >> 3) & 1) == 0 ? 0 : 1);
                } else if (i20 == 5) {
                    st.z0(177, (b16 & 1) == 0 ? 0 : 1);
                    st.z0(178, ((b16 >> 1) & 1) == 0 ? 0 : 1);
                    st.z0(179, ((b16 >> 2) & 1) == 0 ? 0 : 1);
                    st.z0(180, ((b16 >> 3) & 1) == 0 ? 0 : 1);
                    st.z0(181, ((b16 >> 4) & 1) == 0 ? 0 : 1);
                    st.z0(182, ((b16 >> 5) & 1) == 0 ? 0 : 1);
                    st.z0(183, ((b16 >> 6) & 1) == 0 ? 0 : 1);
                }
            } else if (b2 != 38) {
                if (b2 != 70) {
                    if (b2 != 125) {
                        switch (b2) {
                            case 8:
                                d3(bArr, i2 + 2, i3 - 2);
                                break;
                            case 9:
                                if (pt.R != 0) {
                                    e3(bArr[i2 + 2]);
                                }
                                break;
                            case 10:
                                byte b17 = bArr[i2 + 2];
                                byte b18 = bArr[i2 + 3];
                                byte b19 = bArr[i2 + 4];
                                st.z0(117, (b17 >> 7) & 1);
                                st.z0(118, (b17 >> 6) & 1);
                                st.z0(119, (b17 >> 5) & 1);
                                st.z0(120, (b17 >> 4) & 1);
                                int i21 = (b18 >> 4) & 1;
                                st.z0(121, i21);
                                st.z0(128, (b19 >> 4) & 1);
                                int i22 = b18 >> 6;
                                st.z0(185, i22 & 3);
                                st.z0(126, (b19 >> 1) & 1);
                                st.z0(122, (b17 >> 2) & 1);
                                st.z0(123, b17 & 3);
                                st.z0(124, (b18 >> 7) & 1);
                                st.z0(125, i22 & 1);
                                st.z0(127, i21);
                                st.z0(129, (b19 >> 5) & 1);
                                break;
                            case 11:
                                st.z0(130, (((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255)) / 16);
                                break;
                            default:
                                switch (b2) {
                                    case 34:
                                        if (pt.a()) {
                                            u0.d.R2(a3(bArr[i2 + 2] & 255));
                                            u0.d.S2(a3(bArr[i2 + 3] & 255));
                                            u0.d.T2(a3(bArr[i2 + 4] & 255));
                                            u0.d.U2(a3(bArr[i2 + 5] & 255));
                                        }
                                        break;
                                    case 35:
                                        if (pt.a()) {
                                            u0.d.D2(a3(bArr[i2 + 2] & 255));
                                            u0.d.E2(a3(bArr[i2 + 3] & 255));
                                            u0.d.F2(a3(bArr[i2 + 4] & 255));
                                            u0.d.G2(a3(bArr[i2 + 5] & 255));
                                        }
                                        break;
                                    case 36:
                                        byte b20 = bArr[i2 + 2];
                                        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                                            st.z0(2, (b20 >> 6) & 1);
                                            st.z0(1, (b20 >> 7) & 1);
                                        } else {
                                            st.z0(2, (b20 >> 7) & 1);
                                            st.z0(1, (b20 >> 6) & 1);
                                        }
                                        st.z0(4, (b20 >> 5) & 1);
                                        st.z0(3, (b20 >> 4) & 1);
                                        st.z0(5, (b20 >> 3) & 1);
                                        break;
                                    default:
                                        switch (b2) {
                                            case 49:
                                                byte b21 = bArr[i2 + 3];
                                                byte b22 = bArr[i2 + 4];
                                                byte b23 = bArr[i2 + 6];
                                                byte b24 = bArr[i2 + 7];
                                                byte b25 = bArr[i2 + 8];
                                                byte b26 = bArr[i2 + 9];
                                                st.z0(132, b21 & 255);
                                                int i23 = (b22 >> 7) & 1;
                                                int i24 = b22 & 127;
                                                if (i23 == 1) {
                                                    i24 = 255 - i24;
                                                }
                                                st.z0(133, i24);
                                                st.z0(134, ((b23 & 255) << 24) | ((b24 & 255) << 16) | ((b25 & 255) << 8) | (b26 & 255));
                                                break;
                                            case 50:
                                                byte b27 = bArr[i2 + 2];
                                                byte b28 = bArr[i2 + 3];
                                                byte b29 = bArr[i2 + 4];
                                                byte b30 = bArr[i2 + 5];
                                                byte b31 = bArr[i2 + 6];
                                                int i25 = ((b27 & 255) << 8) | (b28 & 255);
                                                st.z0(135, i25);
                                                st.z0(1032, i25);
                                                st.z0(136, ((b29 & 255) << 8) | (b30 & 255));
                                                st.z0(137, b31 & 255);
                                                break;
                                            case 51:
                                                int i26 = i2 + 2;
                                                byte b32 = bArr[i26];
                                                byte b33 = bArr[i26 + 1];
                                                byte b34 = bArr[i26 + 2];
                                                byte b35 = bArr[i26 + 3];
                                                byte b36 = bArr[i26 + 4];
                                                byte b37 = bArr[i26 + 5];
                                                byte b38 = bArr[i26 + 6];
                                                byte b39 = bArr[i26 + 7];
                                                byte b40 = bArr[i26 + 10];
                                                byte b41 = bArr[i26 + 11];
                                                byte b42 = bArr[i26 + 12];
                                                byte b43 = bArr[i26 + 13];
                                                st.z0(138, ((b32 & 255) << 8) | (b33 & 255));
                                                st.z0(139, ((b34 & 255) << 8) | (b35 & 255));
                                                st.z0(140, ((b36 & 255) << 8) | (b37 & 255));
                                                st.z0(141, ((b38 & 255) << 8) | (b39 & 255));
                                                st.z0(142, b40 & 1);
                                                st.z0(143, (b40 >> 1) & 1);
                                                st.z0(144, (b40 >> 2) & 1);
                                                st.z0(145, b41 & 1);
                                                st.z0(146, (b41 >> 1) & 1);
                                                st.z0(147, (b41 >> 2) & 1);
                                                st.z0(148, b42 & 1);
                                                st.z0(149, (b42 >> 1) & 1);
                                                st.z0(150, (b42 >> 2) & 1);
                                                st.z0(151, b43 & 1);
                                                st.z0(152, (b43 >> 1) & 1);
                                                st.z0(153, (b43 >> 2) & 1);
                                                break;
                                            default:
                                                switch (b2) {
                                                    case 65:
                                                        o1.x.A(pt.f9201f, 187, c3(bArr, i2 + 2, i3 - 2));
                                                        break;
                                                    case 66:
                                                        o1.x.A(pt.f9201f, 188, c3(bArr, i2 + 2, i3 - 2));
                                                        break;
                                                    case 67:
                                                        st.z0(189, (bArr[i2 + 2] >> 7) & 1);
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        int i27 = bArr[i2 + 2] & 255;
                        if (i27 != 1) {
                            if (i27 == 3) {
                                int i28 = (((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255)) / 100;
                                st.z0(1031, i28);
                                o1.x.C(pt.f9201f, 1049, new int[]{1, i28}, null, null);
                            } else if (i27 == 8) {
                                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                                this.f4027j = true;
                            }
                        } else if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                            int i29 = i2 + 3;
                            l0.c0.b((bArr[i29] >> 3) & 1, (bArr[i29] >> 4) & 1, 0);
                        } else {
                            int i30 = i2 + 3;
                            l0.c0.a((bArr[i30] >> 3) & 1, (bArr[i30] >> 4) & 1, 0);
                        }
                    }
                } else if (bArr[i2 + 2] == 1) {
                    o1.x.C(pt.f9201f, 190, new int[]{1}, null, null);
                }
            } else if (!this.f4027j) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 7700);
            }
        } else if (pt.a()) {
            byte b44 = bArr[i2 + 2];
            byte b45 = bArr[i2 + 3];
            this.f4022e = (b44 | 128) & 255;
            int i31 = 0;
            while (true) {
                iArr = this.f4023f;
                if (i31 >= iArr.length) {
                    break;
                }
                int i32 = this.f4022e;
                if (i32 == iArr[i31][0]) {
                    if (i32 == 0) {
                        break;
                    }
                    this.f4021d = i31;
                    break;
                }
                i31++;
            }
            int i33 = this.f4022e;
            if (i33 != 134) {
                if (i33 != 135) {
                    int i34 = b45 & 255;
                    if (i34 == 1) {
                        if (i31 < iArr.length) {
                            l0.b0.l0(iArr[i31][1], 0);
                        }
                    } else if (i34 == 0) {
                        int i35 = this.f4021d;
                        if (i35 < iArr.length && i35 != 255) {
                            l0.b0.l0(iArr[i35][1], 1);
                        }
                        this.f4021d = 255;
                    }
                } else if ((b45 & 255) == 1) {
                    int i36 = h0.c.E;
                    if (i36 == 3) {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    } else if (i36 == 4) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                    } else if (i36 != 5) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    } else {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                }
            } else if ((255 & b45) == 1) {
                if (h0.c.E != 4) {
                    l0.b0.l0(13, 0);
                    l0.b0.l0(13, 1);
                } else {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                }
            }
        }
        super.U2(bArr, i2, i3);
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 191) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1) {
            if (T2(iArr, 2)) {
                z.k.s(227, 130, 2, iArr[0], iArr[1]);
            }
            return;
        }
        if (i2 == 96) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 135, 1, iArr[0]);
            return;
        }
        switch (i2) {
            case 3:
                if (T2(iArr, 2)) {
                    z.k.s(227, 131, 2, iArr[0], iArr[1]);
                }
                break;
            case 4:
                if (T2(iArr, 1)) {
                    z.k.s(227, 132, 1, iArr[0]);
                }
                break;
            case 5:
                if (T2(iArr, 1)) {
                    z.k.s(227, 133, 1, iArr[0]);
                }
                break;
            case 6:
                f3(134, (byte) 10, iArr);
                break;
            case 7:
                if (T2(iArr, 1)) {
                    z.k.s(227, 136, 1, iArr[0]);
                }
                break;
            case 8:
                if (T2(iArr, 1)) {
                    z.k.s(227, 144, 1, iArr[0]);
                }
                break;
            case 9:
                if (T2(iArr, 1)) {
                    z.k.s(227, 139, 1, iArr[0]);
                }
                break;
        }
    }

    public final int a3(int i2) {
        if (i2 == 0) {
            return 10;
        }
        return ((i2 * 10) / 7) - 1;
    }

    public final void b3() {
        st.z0(154, 1);
        st.z0(155, 1);
        st.z0(156, 1);
        st.z0(157, 1);
        st.z0(158, 1);
        st.z0(159, 1);
        st.z0(160, 1);
        st.z0(161, 1);
        st.z0(162, 1);
        st.z0(163, 1);
        st.z0(164, 1);
        st.z0(165, 1);
        st.z0(166, 1);
        st.z0(167, 1);
        st.z0(168, 1);
        st.z0(169, 1);
        st.z0(170, 1);
        st.z0(171, 1);
        st.z0(172, 1);
        st.z0(173, 1);
        st.z0(174, 1);
        st.z0(175, 1);
        st.z0(172, 1);
        st.z0(177, 1);
        st.z0(178, 1);
        st.z0(179, 1);
        st.z0(180, 1);
        st.z0(181, 1);
        st.z0(182, 1);
        st.z0(183, 1);
    }

    public final String c3(byte[] bArr, int i2, int i3) {
        int i4 = 0;
        while (i4 < i3 && bArr[i4 + i2] != 0) {
            i4++;
        }
        return new String(bArr, i2, i4);
    }

    public final void d3(byte[] bArr, int i2, int i3) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i2 + i4;
            int i6 = ((bArr[i5] & 240) >> 4) & 255;
            if (i6 == 15) {
                break;
            }
            if (i6 > -1 && i6 < 10) {
                stringBuffer.append((char) (i6 + 48));
            } else if (i6 == 10) {
                stringBuffer.append('*');
            } else if (i6 == 11) {
                stringBuffer.append('#');
            }
            int i7 = bArr[i5] & DhcpPacket.DHCP_DOMAIN_NAME & 255;
            if (i7 == 15) {
                break;
            }
            if (i7 > -1 && i7 < 10) {
                stringBuffer.append((char) (i7 + 48));
            } else if (i7 == 10) {
                stringBuffer.append('*');
            } else if (i7 == 11) {
                stringBuffer.append('#');
            }
        }
        String string = stringBuffer.toString();
        if (st.C0(115, string, this.f4026i)) {
            this.f4026i = string;
        }
    }

    public final void e3(int i2) {
        int i3;
        st.z0(116, i2);
        if (i2 == 0) {
            if (this.f4019b == 1 && (i3 = this.f4020c) != 12) {
                u0.b.f17306c.c(i3);
            }
            this.f4019b = 0;
            return;
        }
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            int i4 = h0.c.G;
            if (i4 != 0 || this.f4019b != 0) {
                if (i4 == 0 || this.f4019b != 0) {
                    return;
                }
                z.k.s(227, 186, 2, 3, 0);
                return;
            }
            this.f4019b = 1;
            this.f4020c = u0.b.D;
            if (u0.b.f17327j != 0) {
                u0.d.M(0);
            }
            if (u0.b.D == 12 && this.f4019b != 0 && y0.f.f18050i != 0) {
                y0.h.u0(-4);
            }
            if (u0.b.D != 12) {
                u0.b.f17306c.c(12);
            }
            if (o1.u.S(u0.b.M1)) {
                App.c().sendOrderedBroadcast(new Intent("com.syu.onstar.xp.yinglang.showpip"), "com.syu.canbus");
                return;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.syu.canbus", "com.syu.carinfo.xp.yinglang.YLOnStarAct"));
            intent.putExtra("onstar", Camera.Parameters.FLASH_MODE_ON);
            intent.setFlags((intent.getFlags() & (-2097153)) | 268435456);
            try {
                App.c().startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    public final void f3(int i2, byte b2, int... iArr) {
        int[] iArr2 = new int[13];
        iArr2[0] = -29;
        iArr2[1] = -122;
        iArr2[2] = 10;
        int length = iArr.length;
        int i3 = length <= 10 ? length : 10;
        for (int i4 = 0; i4 < i3; i4++) {
            iArr2[3 + i4] = (byte) (iArr[i4] & 255);
        }
        for (int i5 = 3 + i3; i5 < 13; i5++) {
            iArr2[i5] = 0;
        }
        z.k.s(iArr2);
    }
}
