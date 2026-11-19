package module.sound;

import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioService;
import android.media.videoeditor.MediaProperties;
import android.net.ConnectivityManager;
import android.net.ProxyProperties;
import android.net.UrlQuerySanitizer;
import android.net.wifi.WifiStateMachine;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.provider.Downloads;
import android.text.Spanned;
import android.util.Log;
import android.util.TimedRemoteCaller;
import android.view.Window;
import android.widget.SpellChecker;
import app.App;
import base.Configure;
import chip.Chip;
import com.syu.jni.ToolsJni;
import com.syu.ms.R;
import java.util.Arrays;
import k0.pt;
import n0.d4;
import n0.k4;
import o1.b0;
import o1.d0;
import o1.h0;
import o1.n;
import o1.o0;
import o1.s0;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class C7738NOR7870 extends AudioDevice {
    public static double[] m9 = {0.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 9.5d, 9.0d, 8.5d, 8.0d, 7.5d, 7.0d, 6.5d, 6.0d, 5.5d, 5.0d, 4.5d, 4.0d, 3.5d, 3.0d, 2.5d, 2.0d, 1.5d, 1.0d, 0.5d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
    public static double[] n9 = {0.0d, 7.0d, 7.0d, 7.0d, 7.0d, 7.0d, 7.0d, 6.8d, 6.5d, 6.2d, 5.9d, 5.6d, 5.2d, 4.8d, 4.4d, 4.0d, 3.6d, 3.2d, 2.8d, 2.4d, 2.0d, 1.6d, 1.2d, 0.8d, 0.5d, 0.3d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
    public static int o9 = 28;
    public static double[] p9 = null;
    public final int A1;
    public final int A2;
    public final int A3;
    public final int A4;
    public final int A5;
    public final int A6;
    public int A7;
    public final int A8;
    public final int B1;
    public final int B2;
    public final int B3;
    public final int B4;
    public final int B5;
    public final int B6;
    public int B7;
    public final int B8;
    public final int C1;
    public final int C2;
    public final int C3;
    public final int C4;
    public final int C5;
    public final double C6;
    public final int C7;
    public final int C8;
    public final int D1;
    public final int D2;
    public final int D3;
    public final int D4;
    public final int D5;
    public final double D6;
    public final int D7;
    public final int D8;
    public final int E1;
    public final int E2;
    public final int E3;
    public final int E4;
    public final int E5;
    public final int[] E6;
    public int[] E7;
    public final int E8;
    public final int F1;
    public final int F2;
    public final int F3;
    public final int F4;
    public final int F5;
    public int[] F6;
    public int[] F7;
    public final int F8;
    public final int G1;
    public final int G2;
    public final int G3;
    public final int G4;
    public final int G5;
    public int[] G6;
    public int[] G7;
    public final int G8;
    public final int H1;
    public final int H2;
    public final int H3;
    public final int H4;
    public final int H5;
    public final int[] H6;
    public int[] H7;
    public final int H8;
    public final boolean I0;
    public final int I1;
    public final int I2;
    public final int I3;
    public final int I4;
    public final int I5;
    public final int[] I6;
    public int[] I7;
    public final int I8;
    public final String J0;
    public final int J1;
    public final int J2;
    public final int J3;
    public final int J4;
    public final int J5;
    public int[] J6;
    public int[] J7;
    public final int J8;
    public final int K0;
    public final int K1;
    public final int K2;
    public final int K3;
    public final int K4;
    public final int K5;
    public final int K6;
    public int[] K7;
    public final int K8;
    public final int L0;
    public final int L1;
    public final int L2;
    public final int L3;
    public final int L4;
    public final int L5;
    public final int L6;
    public int[] L7;
    public final int L8;
    public final int M0;
    public final int M1;
    public final int M2;
    public final int M3;
    public final int M4;
    public final int M5;
    public int[] M6;
    public final int M7;
    public final int M8;
    public final int N0;
    public final int N1;
    public final int N2;
    public final int N3;
    public final int N4;
    public final int N5;
    public int[] N6;
    public final int N7;
    public final int N8;
    public final int O0;
    public final int O1;
    public final int O2;
    public final int O3;
    public final int O4;
    public final int O5;
    public double[] O6;
    public final int O7;
    public final int O8;
    public final int P0;
    public final int P1;
    public final int P2;
    public final int P3;
    public final int P4;
    public final int P5;
    public int[] P6;
    public final int P7;
    public final int P8;
    public final int Q0;
    public final int Q1;
    public final int Q2;
    public final int Q3;
    public final int Q4;
    public final int Q5;
    public final int Q6;
    public int Q7;
    public final int Q8;
    public final int R0;
    public final int R1;
    public final int R2;
    public final int R3;
    public final int R4;
    public final int R5;
    public int[] R6;
    public int[] R7;
    public final int R8;
    public final int S0;
    public final int S1;
    public final int S2;
    public final int S3;
    public final int S4;
    public final int S5;
    public int[] S6;
    public int[] S7;
    public final int S8;
    public final int T0;
    public final int T1;
    public final int T2;
    public final int T3;
    public final int T4;
    public final int T5;
    public int[] T6;
    public int[] T7;
    public final int T8;
    public final int U0;
    public final int U1;
    public final int U2;
    public final int U3;
    public final int U4;
    public final int U5;
    public final int[] U6;
    public int[] U7;
    public final int U8;
    public final int V0;
    public final int V1;
    public final int V2;
    public final int V3;
    public final int V4;
    public final int V5;
    public double[] V6;
    public int[] V7;
    public final int V8;
    public final int W0;
    public final int W1;
    public final int W2;
    public final int W3;
    public final int W4;
    public final int W5;
    public int[] W6;
    public int[] W7;
    public final int W8;
    public final int X0;
    public final int X1;
    public final int X2;
    public final int X3;
    public final int X4;
    public final int X5;
    public int[] X6;
    public final int[] X7;
    public int[] X8;
    public final int Y0;
    public final int Y1;
    public final int Y2;
    public final int Y3;
    public final int Y4;
    public final int Y5;
    public double Y6;
    public boolean Y7;
    public l Y8;
    public final int Z0;
    public final int Z1;
    public final int Z2;
    public final int Z3;
    public final int Z4;
    public final int Z5;
    public int[] Z6;
    public final int Z7;
    public final int Z8;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final int f15702a1;
    public final int a2;
    public final int a3;
    public final int a4;
    public final int a5;
    public final int a6;
    public final int[] a7;
    public final int a8;
    public final int a9;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final int f15703b1;
    public final int b2;
    public final int b3;
    public final int b4;
    public final int b5;
    public final int b6;
    public final int[] b7;
    public final int b8;
    public final int b9;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final int f15704c1;
    public final int c2;
    public final int c3;
    public final int c4;
    public final int c5;
    public final int c6;
    public final int[] c7;
    public final int c8;
    public final int c9;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final int f15705d1;
    public final int d2;
    public final int d3;
    public final int d4;
    public final int d5;
    public final int d6;
    public final int[] d7;
    public final int d8;
    public final int d9;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final int f15706e1;
    public final int e2;
    public final int e3;
    public final int e4;
    public final int e5;
    public final int e6;
    public final int[] e7;
    public final int[] e8;
    public final int e9;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final int f15707f1;
    public final int f2;
    public final int f3;
    public final int f4;
    public final int f5;
    public final int f6;
    public final int[] f7;
    public int[] f8;
    public final int f9;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final int f15708g1;
    public final int g2;
    public final int g3;
    public final int g4;
    public final int g5;
    public final int g6;
    public final int[] g7;
    public int[] g8;
    public final int g9;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final int f15709h1;
    public final int h2;
    public final int h3;
    public final int h4;
    public final int h5;
    public final int h6;
    public final int[] h7;
    public int[] h8;
    public final int h9;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final int f15710i1;
    public final int i2;
    public final int i3;
    public final int i4;
    public final int i5;
    public final int i6;
    public n i7;
    public int[] i8;
    public final int i9;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final int f15711j1;
    public final int j2;
    public final int j3;
    public final int j4;
    public final int j5;
    public final int j6;
    public int j7;
    public int j8;
    public final int j9;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final int f15712k1;
    public final int k2;
    public final int k3;
    public final int k4;
    public final int k5;
    public final int k6;
    public int k7;
    public int k8;
    public final int k9;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final int f15713l1;
    public final int l2;
    public final int l3;
    public final int l4;
    public final int l5;
    public final int l6;
    public int l7;
    public boolean l8;
    public final int l9;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final int f15714m1;
    public final int m2;
    public final int m3;
    public final int m4;
    public final int m5;
    public final int m6;
    public int m7;
    public boolean m8;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final int f15715n1;
    public final int n2;
    public final int n3;
    public final int n4;
    public final int n5;
    public final int n6;
    public AudioManager n7;
    public boolean n8;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final int f15716o1;
    public final int o2;
    public final int o3;
    public final int o4;
    public final int o5;
    public final int o6;
    public boolean o7;
    public boolean o8;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final int f15717p1;
    public final int p2;
    public final int p3;
    public final int p4;
    public final int p5;
    public final int p6;
    public boolean p7;
    public Runnable p8;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final int f15718q1;
    public final int q2;
    public final int q3;
    public final int q4;
    public final int q5;
    public final int q6;
    public int[] q7;
    public Handler q8;
    public final int r1;
    public final int r2;
    public final int r3;
    public final int r4;
    public final int r5;
    public final int r6;
    public int[] r7;
    public Runnable r8;
    public final int s1;
    public final int s2;
    public final int s3;
    public final int s4;
    public final int s5;
    public final int s6;
    public int[] s7;
    public boolean s8;
    public final int t1;
    public final int t2;
    public final int t3;
    public final int t4;
    public final int t5;
    public final int t6;
    public int[] t7;
    public int t8;
    public final int u1;
    public final int u2;
    public final int u3;
    public final int u4;
    public final int u5;
    public final int u6;
    public int[] u7;
    public double[] u8;
    public final int v1;
    public final int v2;
    public final int v3;
    public final int v4;
    public final int v5;
    public final int v6;
    public int[] v7;
    public final int v8;
    public final int w1;
    public final int w2;
    public final int w3;
    public final int w4;
    public final int w5;
    public final int w6;
    public int[] w7;
    public final int w8;
    public final int x1;
    public final int x2;
    public final int x3;
    public final int x4;
    public final int x5;
    public final double x6;
    public int[] x7;
    public boolean x8;
    public final int y1;
    public final int y2;
    public final int y3;
    public final int y4;
    public final int y5;
    public final double y6;
    public final int y7;
    public int[] y8;
    public final int z1;
    public final int z2;
    public final int z3;
    public final int z4;
    public final int z5;
    public final double z6;
    public final int z7;
    public int z8;

    public enum CHANNEL {
        IN1(0),
        IN2(1),
        IN3(2),
        IN4(3),
        IN5(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15725a;

        CHANNEL(int i2) {
            this.f15725a = i2;
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f15726a = new int[9];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15727b;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = 0;
            while (true) {
                this.f15727b = i2;
                int i3 = this.f15727b;
                if (i3 >= 9) {
                    return;
                } else {
                    i2 = i3 + 1;
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7738NOR7870.this.q8.postDelayed(this, TimedRemoteCaller.DEFAULT_CALL_TIMEOUT_MILLIS);
        }
    }

    public class c {
        public c() {
        }

        public int a(double d2) {
            return C7738NOR7870.this.Y8.a(d2, 0);
        }

        public int b(int i2) {
            int i3 = 1;
            if (i2 != 0) {
                i3 = i2 == 1 ? 2 : 4;
            }
            return i3 << 20;
        }

        public int c(int i2) {
            return (i2 == 0 ? 0 : 1) << 20;
        }

        public int[] d(int i2) {
            switch (i2) {
                case 0:
                    return new int[]{8185950, 202657, 8185950, 202657, 8410368, 5655827, 8377344, 5991967, 15360, 4270063, 8421376, 3584482, 8371712, 6523717, 19456, 2668149, 8432384, 1043987, 8366080, 5417184, 21760, 4716297, 8406084, 8386860};
                case 1:
                    return new int[]{8086477, 302130, 8086477, 302130, 8421376, 3584482, 8371712, 6523717, 23040, 5907207, 8437760, 3792305, 8363264, 4250630, 29184, 3060681, 8454144, 2946610, 8354560, 6691549, 32768, 1473305, 8406084, 8386860};
                case 2:
                    return new int[]{7891195, 497412, 7891195, 497412, 8443136, 6423565, 8360448, 2675785, 38400, 8187892, 8470528, 1049465, 8345856, 5469432, 48640, 1968813, 8497664, 1149006, 8331008, 6508815, 54528, 574503, 8406084, 8386860};
                case 3:
                    return new int[]{7653854, 734753, 7653854, 734753, 8470528, 1049465, 8345856, 5469432, 57856, 791596, 8511232, 108640, 8323584, 3241763, 72704, 5485980, 8551680, 1029854, 8300544, 3540650, 81408, 4709236, 8406084, 8386860};
                case 4:
                    return new int[]{7423875, 964732, 7423875, 964732, 8497664, 1149006, 8331008, 6508815, 76800, 8113766, 8551680, 1029854, 8300544, 3540650, 96768, 5124729, 8605184, 6141924, 8268800, 2594156, 108288, 3070985, 8406084, 8386860};
                case 5:
                    return new int[]{7201096, 1187511, 7201096, 1187511, 8524544, 6731710, 8315904, 5847835, 96000, 4995304, 8591872, 3845064, 8276736, 6549509, 120832, 904057, 8658432, 8171931, 8235776, 4107576, 134912, 4086036, 8406084, 8386860};
                case 6:
                    return new int[]{6985350, 1403257, 6985350, 1403257, 8551680, 1029854, 8300544, 3540650, 114944, 8220133, 8632064, 197465, 8252416, 4064410, 144640, 1231477, 8711424, 7194704, 8201728, 134427, 161280, 7791831, 8406084, 8386860};
                case 7:
                    return new int[]{6574299, 1814308, 6574299, 1814308, 8605184, 6141924, 8268800, 2594156, 153088, 171943, 8711424, 7194704, 8201728, 134427, 191744, 7217171, 8816384, 4904041, 8129792, 2681567, 213760, 6647057, 8406084, 8386860};
                default:
                    return null;
            }
        }
    }

    public class d {
        public d() {
        }
    }

    public class e {
        public e() {
        }

        public int a(double d2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            return C7738NOR7870.this.Y8.a(dPow, 2);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f15733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f15734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f15735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f15736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f15737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f15738f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f15739g;

        public f() {
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0184  */
        /* JADX WARN: Code duplicated, block: B:19:0x01bd  */
        public int[] a(int i2, int i3, int i4, double d2, double d3, int i5) {
            f fVar;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            b(i3, i4, d2, d3);
            double d11 = 0.0d;
            double d12 = 1.0d;
            if (i3 != 0) {
                if (i3 == 1) {
                    fVar = this;
                    d4 = 2.0d;
                    double d13 = fVar.f15737e;
                    d5 = d13 + 1.0d;
                    double d14 = fVar.f15735c;
                    d6 = ((1.0d - d14) / 2.0d) / d5;
                    d7 = (1.0d - d14) / d5;
                    d8 = (-(1.0d - d13)) / d5;
                    d9 = (d14 * 2.0d) / d5;
                    d10 = 1.0d - d14;
                } else if (i3 == 2) {
                    fVar = this;
                    double d15 = fVar.f15737e;
                    double d16 = fVar.f15738f;
                    double d17 = (d15 / d16) + 1.0d;
                    double d18 = fVar.f15735c;
                    double d19 = (d18 * (-2.0d)) / d17;
                    d9 = (d18 * 2.0d) / d17;
                    d11 = (1.0d - (d15 * d16)) / d17;
                    d7 = d19;
                    d12 = ((d15 * d16) + 1.0d) / d17;
                    d8 = (-(1.0d - (d15 / d16))) / d17;
                } else if (i3 == 3) {
                    fVar = this;
                    double dSqrt = Math.sqrt(fVar.f15738f / d2);
                    fVar.f15739g = dSqrt;
                    double d20 = fVar.f15738f;
                    double d21 = fVar.f15735c;
                    double d22 = fVar.f15734b;
                    double d23 = ((d20 + 1.0d) - ((d20 - 1.0d) * d21)) + (dSqrt * d22);
                    double d24 = ((((d20 + 1.0d) + ((d20 - 1.0d) * d21)) - (dSqrt * d22)) * d20) / d23;
                    double d25 = (((-2.0d) * d20) * ((d20 - 1.0d) + ((d20 + 1.0d) * d21))) / d23;
                    double d26 = (-(((d20 + 1.0d) - ((d20 - 1.0d) * d21)) - (dSqrt * d22))) / d23;
                    double d27 = (-(((d20 - 1.0d) - ((d20 + 1.0d) * d21)) * 2.0d)) / d23;
                    d12 = (d20 * (((d20 + 1.0d) + ((d20 - 1.0d) * d21)) + (dSqrt * d22))) / d23;
                    d8 = d26;
                    d7 = d25;
                    d9 = d27;
                    d11 = d24;
                } else if (i3 != 4) {
                    d8 = 0.0d;
                    d9 = 0.0d;
                    fVar = this;
                    d7 = 0.0d;
                } else {
                    double dSqrt2 = Math.sqrt(this.f15738f / d2);
                    this.f15739g = dSqrt2;
                    double d28 = this.f15738f;
                    double d29 = this.f15735c;
                    double d30 = this.f15734b;
                    double d31 = d28 + 1.0d + ((d28 - 1.0d) * d29) + (dSqrt2 * d30);
                    double d32 = ((((d28 + 1.0d) - ((d28 - 1.0d) * d29)) - (dSqrt2 * d30)) * d28) / d31;
                    double d33 = ((2.0d * d28) * ((d28 - 1.0d) - ((d28 + 1.0d) * d29))) / d31;
                    double d34 = (-(((d28 + 1.0d) + ((d28 - 1.0d) * d29)) - (dSqrt2 * d30))) / d31;
                    double d35 = (-(((d28 - 1.0d) + ((d28 + 1.0d) * d29)) * (-2.0d))) / d31;
                    double d36 = (d28 * (((d28 + 1.0d) - ((d28 - 1.0d) * d29)) + (dSqrt2 * d30))) / d31;
                    d11 = d32;
                    fVar = this;
                    d8 = d34;
                    d7 = d33;
                    d9 = d35;
                    d12 = d36;
                }
                return i2 == 0 ? new int[]{C7738NOR7870.this.Y8.a(d11, i5), C7738NOR7870.this.Y8.a(d7, i5), C7738NOR7870.this.Y8.a(d8, i5), C7738NOR7870.this.Y8.a(d9, i5), C7738NOR7870.this.Y8.a(d12, i5)} : new int[]{C7738NOR7870.this.Y8.b(d11, i5), C7738NOR7870.this.Y8.c(d11, i5), C7738NOR7870.this.Y8.b(d7, i5), C7738NOR7870.this.Y8.c(d7, i5), C7738NOR7870.this.Y8.b(d8, i5), C7738NOR7870.this.Y8.c(d8, i5), C7738NOR7870.this.Y8.b(d9, i5), C7738NOR7870.this.Y8.c(d9, i5), C7738NOR7870.this.Y8.b(d12, i5), C7738NOR7870.this.Y8.c(d12, i5)};
            }
            fVar = this;
            d4 = 2.0d;
            double d37 = fVar.f15737e;
            d5 = d37 + 1.0d;
            double d38 = fVar.f15735c;
            d6 = ((d38 + 1.0d) / 2.0d) / d5;
            d7 = (-(d38 + 1.0d)) / d5;
            d8 = (-(1.0d - d37)) / d5;
            d9 = (d38 * 2.0d) / d5;
            d10 = d38 + 1.0d;
            d12 = (d10 / d4) / d5;
            d11 = d6;
            if (i2 == 0) {
            }
        }

        public void b(int i2, int i3, double d2, double d3) {
            double d4 = (((double) i3) * 6.283185307179586d) / 48000.0d;
            this.f15733a = d4;
            this.f15734b = Math.sin(d4);
            this.f15735c = Math.cos(this.f15733a);
            this.f15737e = this.f15734b / (d2 * 2.0d);
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                this.f15738f = Math.pow(10.0d, d3 / 40.0d);
            } else {
                this.f15738f = Math.sqrt(Math.pow(10.0d, d3 / 20.0d));
            }
        }

        public void c(int i2, int i3, double d2, double d3) {
            double d4 = (((double) i3) * 6.283185307179586d) / 48000.0d;
            this.f15733a = d4;
            this.f15734b = Math.sin(d4);
            this.f15735c = Math.cos(this.f15733a);
            this.f15736d = Math.tan(this.f15733a / 2.0d);
            this.f15737e = this.f15734b / (d2 * 2.0d);
            if (i2 == 2 || i2 == 3 || i2 == 4 || (i2 >= 5 && i2 <= 20)) {
                this.f15738f = Math.pow(10.0d, d3 / 40.0d);
            } else {
                this.f15738f = Math.sqrt(Math.pow(10.0d, d3 / 20.0d));
            }
        }

        /* JADX WARN: Code duplicated, block: B:56:0x0242 A[PHI: r15
          0x0242: PHI (r15v1 double) = (r15v0 double), (r15v3 double), (r15v4 double), (r15v5 double) binds: [B:55:0x0240, B:51:0x022a, B:46:0x0207, B:42:0x01eb] A[DONT_GENERATE, DONT_INLINE]] */
        public int[] d(int i2, int i3, int i4, int i5, double d2, double d3, int i6) {
            double d4;
            double dPow;
            double d5;
            double d6;
            double dPow2;
            double dPow3;
            double d7;
            double d8;
            double d9;
            double d10;
            double dPow4;
            c(i3, i5, 0.70711d, 10.0d);
            if (i3 == 5) {
                d4 = 1.0d;
                if (i4 != 0) {
                    dPow = d4;
                    dPow3 = 0.0d;
                    d5 = 0.0d;
                    d6 = 0.0d;
                    dPow2 = 0.0d;
                } else {
                    double d11 = this.f15735c / (this.f15734b + 1.0d);
                    dPow = (1.0d - d11) / 2.0d;
                    d5 = dPow;
                    d6 = 0.0d;
                    dPow2 = d11;
                    dPow3 = 0.0d;
                }
            } else if (i3 == 6) {
                d4 = 1.0d;
                if (i4 != 0) {
                    dPow = d4;
                    dPow3 = 0.0d;
                    d5 = 0.0d;
                    d6 = 0.0d;
                    dPow2 = 0.0d;
                } else {
                    dPow2 = (1.0d - this.f15734b) / this.f15735c;
                    double d12 = (dPow2 + 1.0d) / 2.0d;
                    dPow = d12;
                    d5 = -d12;
                    dPow3 = 0.0d;
                    d6 = 0.0d;
                }
            } else if (i3 == 7) {
                d4 = 1.0d;
                if (i4 == 0) {
                    double d13 = this.f15737e;
                    d7 = d13 + 1.0d;
                    double d14 = this.f15735c;
                    d8 = ((1.0d - d14) / 2.0d) / d7;
                    d5 = (1.0d - d14) / d7;
                    dPow3 = (-(1.0d - d13)) / d7;
                    d9 = (d14 * 2.0d) / d7;
                    d10 = 1.0d - d14;
                    d6 = d8;
                    dPow = (d10 / 2.0d) / d7;
                    dPow2 = d9;
                }
                dPow = d4;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 == 8) {
                d4 = 1.0d;
                if (i4 == 0) {
                    double d15 = this.f15737e;
                    d7 = d15 + 1.0d;
                    double d16 = this.f15735c;
                    d8 = ((d16 + 1.0d) / 2.0d) / d7;
                    d5 = (-(d16 + 1.0d)) / d7;
                    dPow3 = (-(1.0d - d15)) / d7;
                    d9 = (d16 * 2.0d) / d7;
                    d10 = d16 + 1.0d;
                    d6 = d8;
                    dPow = (d10 / 2.0d) / d7;
                    dPow2 = d9;
                }
                dPow = d4;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 == 11) {
                if (i4 <= 1) {
                    double d17 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 8.0d;
                    double dCos = Math.cos(d17) * 2.0d;
                    double d18 = this.f15736d;
                    double dPow5 = (dCos * d18) + 1.0d + Math.pow(d18, 2.0d);
                    double dPow6 = Math.pow(this.f15736d, 2.0d) / dPow5;
                    double dCos2 = Math.cos(d17) * 2.0d;
                    double d19 = this.f15736d;
                    dPow3 = (((dCos2 * d19) - 1.0d) - Math.pow(d19, 2.0d)) / dPow5;
                    dPow4 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow5;
                    dPow = dPow6;
                    d5 = dPow6 * 2.0d;
                    dPow2 = dPow4;
                    d6 = dPow;
                }
                dPow3 = 0.0d;
                dPow = 1.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 != 12) {
                if (i3 != 15) {
                    if (i3 != 16) {
                        if (i3 == 19) {
                            double d20 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 16.0d;
                            double dCos3 = Math.cos(d20) * 2.0d;
                            double d21 = this.f15736d;
                            double dPow7 = (dCos3 * d21) + 1.0d + Math.pow(d21, 2.0d);
                            double dPow8 = Math.pow(this.f15736d, 2.0d) / dPow7;
                            double dCos4 = Math.cos(d20) * 2.0d;
                            double d22 = this.f15736d;
                            dPow3 = (((dCos4 * d22) - 1.0d) - Math.pow(d22, 2.0d)) / dPow7;
                            dPow = dPow8;
                            dPow2 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow7;
                            d6 = dPow;
                            d5 = dPow8 * 2.0d;
                        } else if (i3 == 20) {
                            double d23 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 16.0d;
                            double dCos5 = Math.cos(d23) * 2.0d;
                            double d24 = this.f15736d;
                            double dPow9 = (dCos5 * d24) + 1.0d + Math.pow(d24, 2.0d);
                            double d25 = 1.0d / dPow9;
                            double dCos6 = Math.cos(d23) * 2.0d;
                            double d26 = this.f15736d;
                            double dPow10 = (((dCos6 * d26) - 1.0d) - Math.pow(d26, 2.0d)) / dPow9;
                            dPow = d25;
                            dPow2 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow9;
                            d5 = d25 * (-2.0d);
                            d6 = dPow;
                            dPow3 = dPow10;
                        }
                    } else if (i4 <= 2) {
                        double d27 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 12.0d;
                        double dCos7 = Math.cos(d27) * 2.0d;
                        double d28 = this.f15736d;
                        double dPow11 = (dCos7 * d28) + 1.0d + Math.pow(d28, 2.0d);
                        double d29 = 1.0d / dPow11;
                        d5 = d29 * (-2.0d);
                        double dCos8 = Math.cos(d27) * 2.0d;
                        double d30 = this.f15736d;
                        dPow3 = (((dCos8 * d30) - 1.0d) - Math.pow(d30, 2.0d)) / dPow11;
                        dPow4 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow11;
                        dPow = d29;
                        dPow2 = dPow4;
                        d6 = dPow;
                    }
                } else if (i4 <= 2) {
                    double d31 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 12.0d;
                    double dCos9 = Math.cos(d31) * 2.0d;
                    double d32 = this.f15736d;
                    double dPow12 = (dCos9 * d32) + 1.0d + Math.pow(d32, 2.0d);
                    dPow = Math.pow(this.f15736d, 2.0d) / dPow12;
                    d5 = dPow * 2.0d;
                    double dCos10 = Math.cos(d31) * 2.0d;
                    double d33 = this.f15736d;
                    double dPow13 = (((dCos10 * d33) - 1.0d) - Math.pow(d33, 2.0d)) / dPow12;
                    dPow2 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow12;
                    dPow3 = dPow13;
                    d6 = dPow;
                }
                dPow = 1.0d;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i4 > 1) {
                dPow3 = 0.0d;
                dPow = 1.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else {
                double d34 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 8.0d;
                double dCos11 = Math.cos(d34) * 2.0d;
                double d35 = this.f15736d;
                double dPow14 = (dCos11 * d35) + 1.0d + Math.pow(d35, 2.0d);
                d6 = 1.0d / dPow14;
                double dCos12 = Math.cos(d34) * 2.0d;
                double d36 = this.f15736d;
                dPow3 = (((dCos12 * d36) - 1.0d) - Math.pow(d36, 2.0d)) / dPow14;
                dPow2 = ((1.0d - Math.pow(this.f15736d, 2.0d)) * 2.0d) / dPow14;
                d5 = d6 * (-2.0d);
                dPow = d6;
            }
            return i2 == 0 ? new int[]{C7738NOR7870.this.Y8.a(d6, i6), C7738NOR7870.this.Y8.a(d5, i6), C7738NOR7870.this.Y8.a(dPow3, i6), C7738NOR7870.this.Y8.a(dPow2, i6), C7738NOR7870.this.Y8.a(dPow, i6)} : new int[]{C7738NOR7870.this.Y8.b(d6, i6), C7738NOR7870.this.Y8.c(d6, i6), C7738NOR7870.this.Y8.b(d5, i6), C7738NOR7870.this.Y8.c(d5, i6), C7738NOR7870.this.Y8.b(dPow3, i6), C7738NOR7870.this.Y8.c(dPow3, i6), C7738NOR7870.this.Y8.b(dPow2, i6), C7738NOR7870.this.Y8.c(dPow2, i6), C7738NOR7870.this.Y8.b(dPow, i6), C7738NOR7870.this.Y8.c(dPow, i6)};
        }
    }

    public class g {
        public g() {
        }

        public int a(double d2, int i2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            if (i2 != 0) {
                dPow = -dPow;
            }
            return C7738NOR7870.this.Y8.a(dPow, 2);
        }
    }

    public class h {
        public h() {
        }

        public int a(int i2) {
            if (i2 == 0) {
                return -145;
            }
            return (int) (Math.log10(((double) i2) / Math.pow(2.0d, 23.0d)) * 20.0d);
        }
    }

    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f15743a = 0.0d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f15744b = -145.0d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f15745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f15746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f15747e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f15748f;

        public i() {
        }

        public int[] a(int i2, int i3, double d2, int i4) {
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            h(i2, i3, d2);
            double d10 = 0.0d;
            if (i2 != 0) {
                if (i2 != 1) {
                    d4 = 0.0d;
                    d8 = 0.0d;
                    d7 = 1.0d;
                    d9 = 0.0d;
                } else {
                    double d11 = this.f15748f;
                    double d12 = d11 + 1.0d;
                    double d13 = this.f15747e;
                    d3 = ((1.0d - d13) / 2.0d) / d12;
                    double d14 = (1.0d - d13) / d12;
                    d5 = (-(1.0d - d11)) / d12;
                    d6 = (d13 * 2.0d) / d12;
                    d7 = ((1.0d - d13) / 2.0d) / d12;
                    d4 = d14;
                }
                return new int[]{C7738NOR7870.this.Y8.a(d10, i4), C7738NOR7870.this.Y8.a(d4, i4), C7738NOR7870.this.Y8.a(d9, i4), C7738NOR7870.this.Y8.a(d8, i4), C7738NOR7870.this.Y8.a(d7, i4)};
            }
            double d15 = this.f15748f;
            double d16 = d15 + 1.0d;
            double d17 = this.f15747e;
            d3 = ((d17 + 1.0d) / 2.0d) / d16;
            d4 = (-(d17 + 1.0d)) / d16;
            d5 = (-(1.0d - d15)) / d16;
            d6 = (d17 * 2.0d) / d16;
            d7 = ((d17 + 1.0d) / 2.0d) / d16;
            d8 = d6;
            d9 = d5;
            d10 = d3;
            return new int[]{C7738NOR7870.this.Y8.a(d10, i4), C7738NOR7870.this.Y8.a(d4, i4), C7738NOR7870.this.Y8.a(d9, i4), C7738NOR7870.this.Y8.a(d8, i4), C7738NOR7870.this.Y8.a(d7, i4)};
        }

        public int b(double d2) {
            return C7738NOR7870.this.Y8.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int c(double d2) {
            return C7738NOR7870.this.Y8.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int d(double d2) {
            return C7738NOR7870.this.Y8.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int e(double d2) {
            return C7738NOR7870.this.Y8.a(d2, 1);
        }

        public int f(double d2) {
            return C7738NOR7870.this.Y8.a(1.0d - d2, 1);
        }

        public int g(double d2) {
            return C7738NOR7870.this.Y8.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public void h(int i2, int i3, double d2) {
            double d3 = (((double) i3) * 6.283185307179586d) / 48000.0d;
            this.f15745c = d3;
            this.f15746d = Math.sin(d3);
            this.f15747e = Math.cos(this.f15745c);
            this.f15748f = this.f15746d / (d2 * 2.0d);
        }
    }

    public class j {
        public j() {
        }

        public int a(int i2) {
            return (i2 == 0 ? 1 : 2) * 16;
        }
    }

    public class k {
        public k() {
        }

        public int a(double d2, int i2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            if (i2 != 0) {
                dPow = -dPow;
            }
            return C7738NOR7870.this.Y8.a(dPow, 2);
        }
    }

    public class l {
        public l() {
        }

        public int a(double d2, int i2) {
            double d3 = d(-8388608.0d, e(8388607.0d, d2 * ((double) ((float) Math.pow(2.0d, 23 - i2)))));
            if (d3 < 0.0d) {
                d3 += 1.6777216E7d;
            }
            return (int) f(d3 + 0.5d, 0.0d, 1.6777215E7d);
        }

        public int b(double d2, int i2) {
            double d3 = d(-32768.0d, e(32767.99998474d, d2 * Math.pow(2.0d, 15 - i2)));
            if (d3 < 0.0d) {
                d3 += 65536.0d;
            }
            return ((int) f(d3, 0.0d, 65535.0d)) * 256;
        }

        public int c(double d2, int i2) {
            double d3 = d(-32768.0d, e(32767.99998474d, d2 * Math.pow(2.0d, 15 - i2)));
            if (d3 < 0.0d) {
                d3 += 65536.0d;
            }
            return (int) f(((d3 - ((double) ((int) d3))) * 8388608.0d) + 0.5d, 0.0d, 8388607.0d);
        }

        public double d(double d2, double d3) {
            return Math.max(d2, d3);
        }

        public double e(double d2, double d3) {
            return Math.min(d2, d3);
        }

        public double f(double d2, double d3, double d4) {
            return Math.max(Math.min(d2, d4), d3);
        }
    }

    public C7738NOR7870(n nVar) {
        super(36, 3);
        this.I0 = false;
        this.J0 = "C7738N";
        this.K0 = 0;
        this.L0 = 1;
        this.M0 = 2;
        this.N0 = 4;
        this.O0 = 7;
        this.P0 = 8;
        this.Q0 = 9;
        this.R0 = 11;
        this.S0 = 14;
        this.T0 = 19;
        this.U0 = 24;
        this.V0 = 25;
        this.W0 = 26;
        this.X0 = 27;
        this.Y0 = 37;
        this.Z0 = 38;
        this.f15702a1 = 48;
        this.f15703b1 = 49;
        this.f15704c1 = 50;
        this.f15705d1 = 51;
        this.f15706e1 = 52;
        this.f15707f1 = 53;
        this.f15708g1 = 54;
        this.f15709h1 = 55;
        this.f15710i1 = 56;
        this.f15711j1 = 57;
        this.f15712k1 = 0;
        this.f15713l1 = 1;
        this.f15714m1 = 2;
        this.f15715n1 = 3;
        this.f15716o1 = 4;
        this.f15717p1 = 5;
        this.f15718q1 = 6;
        this.r1 = 58;
        this.s1 = 59;
        this.t1 = 60;
        this.u1 = 61;
        this.v1 = 62;
        this.w1 = 63;
        this.x1 = 7;
        this.y1 = 8;
        this.z1 = 9;
        this.A1 = 10;
        this.B1 = 11;
        this.C1 = 12;
        this.D1 = 13;
        this.E1 = 64;
        this.F1 = 65;
        this.G1 = 75;
        this.H1 = 85;
        this.I1 = 95;
        this.J1 = 105;
        this.K1 = 115;
        this.L1 = 125;
        this.M1 = 135;
        this.N1 = 145;
        this.O1 = 155;
        this.P1 = 165;
        this.Q1 = 175;
        this.R1 = 185;
        this.S1 = 195;
        this.T1 = 205;
        this.U1 = 215;
        this.V1 = 225;
        this.W1 = 235;
        this.X1 = 240;
        this.Y1 = i.a.Theme_preferenceFragmentStyle;
        this.Z1 = 250;
        this.a2 = 255;
        this.b2 = 260;
        this.c2 = 265;
        this.d2 = i.a.Theme_findOnPagePreviousDrawable;
        this.e2 = 275;
        this.f2 = BluetoothClass.Device.COMPUTER_WEARABLE;
        this.g2 = 285;
        this.h2 = 290;
        this.i2 = 295;
        this.j2 = 300;
        this.k2 = 305;
        this.l2 = 310;
        this.m2 = 315;
        this.n2 = 320;
        this.o2 = 325;
        this.p2 = 330;
        this.q2 = 331;
        this.r2 = 333;
        this.s2 = 336;
        this.t2 = 337;
        this.u2 = 338;
        this.v2 = 340;
        this.w2 = 343;
        this.x2 = 344;
        this.y2 = 346;
        this.z2 = 349;
        this.A2 = SpellChecker.WORD_ITERATOR_INTERVAL;
        this.B2 = 351;
        this.C2 = 352;
        this.D2 = 353;
        this.E2 = 354;
        this.F2 = 356;
        this.G2 = 359;
        this.H2 = MediaProperties.HEIGHT_360;
        this.I2 = 362;
        this.J2 = 365;
        this.K2 = 370;
        this.L2 = 375;
        this.M2 = 380;
        this.N2 = 385;
        this.O2 = 390;
        this.P2 = 395;
        this.Q2 = 400;
        this.R2 = UrlQuerySanitizer.IllegalCharacterValueSanitizer.URL_AND_SPACE_LEGAL;
        this.S2 = 410;
        this.T2 = 415;
        this.U2 = 420;
        this.V2 = 425;
        this.W2 = 430;
        this.X2 = 431;
        this.Y2 = 433;
        this.Z2 = 436;
        this.a3 = 437;
        this.b3 = 439;
        this.c3 = 442;
        this.d3 = 443;
        this.e3 = 445;
        this.f3 = 448;
        this.g3 = 449;
        this.h3 = 451;
        this.i3 = 454;
        this.j3 = 455;
        this.k3 = 456;
        this.l3 = 461;
        this.m3 = 466;
        this.n3 = 471;
        this.o3 = 476;
        this.p3 = 481;
        this.q3 = 486;
        this.r3 = Downloads.Impl.STATUS_UNKNOWN_ERROR;
        this.s3 = Downloads.Impl.STATUS_HTTP_EXCEPTION;
        this.t3 = 501;
        this.u3 = 502;
        this.v3 = 503;
        this.w3 = 504;
        this.x3 = 505;
        this.y3 = 506;
        this.z3 = 507;
        this.A3 = 508;
        this.B3 = 509;
        this.C3 = 510;
        this.D3 = 306;
        this.E3 = 0;
        this.F3 = 26;
        this.G3 = 53;
        this.H3 = 54;
        this.I3 = 68;
        this.J3 = 69;
        this.K3 = 70;
        this.L3 = 72;
        this.M3 = 86;
        this.N3 = 87;
        this.O3 = 88;
        this.P3 = 102;
        this.Q3 = 103;
        this.R3 = 104;
        this.S3 = 106;
        this.T3 = 130;
        this.U3 = 154;
        this.V3 = 180;
        this.W3 = 181;
        this.X3 = 182;
        this.Y3 = 203;
        this.Z3 = 204;
        this.a4 = 205;
        this.b4 = 206;
        this.c4 = 305;
        this.d4 = 0;
        this.e4 = 1;
        this.f4 = 2;
        this.g4 = 3;
        this.h4 = 307;
        this.i4 = 312;
        this.j4 = 313;
        this.k4 = 318;
        this.l4 = 323;
        this.m4 = 328;
        this.n4 = 333;
        this.o4 = 338;
        this.p4 = 343;
        this.q4 = 348;
        this.r4 = 353;
        this.s4 = 354;
        this.t4 = 356;
        this.u4 = 359;
        this.v4 = MediaProperties.HEIGHT_360;
        this.w4 = 361;
        this.x4 = 363;
        this.y4 = 366;
        this.z4 = 367;
        this.A4 = 368;
        this.B4 = 370;
        this.C4 = 372;
        this.D4 = 373;
        this.E4 = 374;
        this.F4 = 375;
        this.G4 = 376;
        this.H4 = 377;
        this.I4 = 378;
        this.J4 = 379;
        this.K4 = 381;
        this.L4 = 4;
        this.M4 = 5;
        this.N4 = 6;
        this.O4 = 7;
        this.P4 = 384;
        this.Q4 = 389;
        this.R4 = 390;
        this.S4 = 395;
        this.T4 = 400;
        this.U4 = UrlQuerySanitizer.IllegalCharacterValueSanitizer.URL_AND_SPACE_LEGAL;
        this.V4 = 410;
        this.W4 = 415;
        this.X4 = 420;
        this.Y4 = 425;
        this.Z4 = 430;
        this.a5 = 431;
        this.b5 = 432;
        this.c5 = 433;
        this.d5 = 434;
        this.e5 = 436;
        this.f5 = 439;
        this.g5 = 440;
        this.h5 = 441;
        this.i5 = 442;
        this.j5 = 443;
        this.k5 = 444;
        this.l5 = 446;
        this.m5 = 449;
        this.n5 = 450;
        this.o5 = 451;
        this.p5 = 453;
        this.q5 = 456;
        this.r5 = 8;
        this.s5 = 9;
        this.t5 = 457;
        this.u5 = 462;
        this.v5 = 467;
        this.w5 = 472;
        this.x5 = 477;
        this.y5 = 482;
        this.z5 = 487;
        this.A5 = Downloads.Impl.STATUS_FILE_ERROR;
        this.B5 = Downloads.Impl.STATUS_TOO_MANY_REDIRECTS;
        this.C5 = Downloads.Impl.STATUS_BLOCKED;
        this.D5 = 500;
        this.E5 = 503;
        this.F5 = 10;
        this.G5 = 11;
        this.H5 = 504;
        this.I5 = 509;
        this.J5 = 514;
        this.K5 = 519;
        this.L5 = BluetoothClass.Device.PHONE_SMART;
        this.M5 = 529;
        this.N5 = 534;
        this.O5 = 539;
        this.P5 = 544;
        this.Q5 = 545;
        this.R5 = 547;
        this.S5 = 550;
        this.T5 = 551;
        this.U5 = 552;
        this.V5 = 553;
        this.W5 = 554;
        this.X5 = 555;
        this.Y5 = 48000;
        this.Z5 = 0;
        this.a6 = 1;
        this.b6 = 0;
        this.c6 = 1;
        this.d6 = 2;
        this.e6 = 3;
        this.f6 = 4;
        this.g6 = 5;
        this.h6 = 6;
        this.i6 = 7;
        this.j6 = 8;
        this.k6 = 9;
        this.l6 = 10;
        this.m6 = 11;
        this.n6 = 12;
        this.o6 = 13;
        this.p6 = 14;
        this.q6 = 15;
        this.r6 = 16;
        this.s6 = 17;
        this.t6 = 18;
        this.u6 = 19;
        this.v6 = 20;
        this.w6 = 21;
        this.x6 = -144.0d;
        this.y6 = 12.0d;
        this.z6 = -145.0d;
        this.A6 = 0;
        this.B6 = 1;
        this.C6 = -40.0d;
        this.D6 = 0.0d;
        this.E6 = new int[]{0, 15, 1, 140, 2, 3, 3, 144, 4, 39, 5, 144, 6, 39, 7, 144, 8, 39, 9, 16, 10, 39, 11, 144, 12, 39, 13, 16, 14, 19, 15, 16, 16, 19, 17, 16, 18, 4, 19, 8, 20, 0, 21, 17, 22, 16, 23, 17, 24, 17, 25, 17, 26, 17, 27, 20, 28, 0, 29, 102, 30, 22, 31, 0, 32, 17, 33, 22, 34, 0, 35, 15, 36, 20, 37, 15, 38, 0, 39, 21, 40, 0, 41, 31, 42, 33, 43, 1, 44, 26, 45, 32, 46, 0, 47, 29, 48, 25, 49, 17, 50, 18, 51, 0, 52, 0, 53, 0, 54, 0, 55, 13, 56, 19, 57, 7, 58, 20, 59, 0, 60, 0, 61, 19, 62, 20, 63, 28, 64, 28, 65, 30, 66, 0, 67, 0, 68, 0, 69, 0, 70, 0, 71, 0, 72, 0, 73, 34, 74, 0, 75, 3, 76, 0, 77, 0, 78, 0, 79, 50, 80, 0, 81, 48, 82, 0, 83, 0, 84, 0, 85, 0, 86, 0, 87, 34, 88, 59, 89, 0, 90, 0, 91, 80, 92, 92, 93, 0, 94, 0, 95, 48, 96, 48, 97, 48, 98, 48, 99, 48, 100, 0, 101, 0, 102, 1, 103, 0, 104, 24, 105, 24, 106, 24, 107, 24, 108, 0, 109, 0, 110, 0, 111, 0, 112, 0, 113, 0, 114, 0, 115, 0, 116, 0, 117, 0, 118, 0, 119, 0, 120, 0, 121, 0, 122, 0, 123, 0, 124, 0, 125, 0, 126, 0, 127, 4, 128, 10, 129, 1, 130, 0, 131, 62, 132, i.a.Theme_actionModeFindDrawable, 133, 31, 134, 0, 135, 0, 144, 0, 145, 0, 146, 0, 147, 0, 148, 0, 149, 0};
        this.F6 = null;
        this.G6 = null;
        this.H6 = new int[]{0, 2, 63, 0, 2, 63, 0, 4, 127, 0, 4, 127, 0, 6, 191, 0, 6, 191, 0, 8, 255, 0, 8, 255, 0, 11, 63, 0, 11, 63, 0, 13, 127, 0, 13, 127};
        this.I6 = new int[]{0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 3, 231, 0, 3, 231, 0, 3, 231, 0, 3, 231, 0, 3, 231, 0, 3, 231, 0, 3, 231};
        this.J6 = new int[]{20, 24, 29, 36, 45, 53, 65, 80, 100, 120, 140, 170, 210, 260, 320, 390, 470, 570, 700, 850, 1000, 1300, 1600, 1900, 2300, 2800, 3400, 4100, 5000, 6100, 7500, 9000, 11000, 14000, 17000, Window.PROGRESS_SECONDARY_START};
        this.K6 = 120;
        this.L6 = 70;
        this.M6 = new int[]{-1450, -600, -520, -460, -410, -370, -330, -300, -280, -270, -260, -250, -240, -230, -220, -210, AudioService.STREAM_REMOTE_MUSIC, -190, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0};
        this.N6 = new int[]{-1450, -480, -420, -370, -330, -300, -270, -250, -230, -220, -210, AudioService.STREAM_REMOTE_MUSIC, -190, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0, 10, 20, 30, 40, 50};
        this.O6 = new double[]{1.6d, 1.4d, 1.35d, 1.32d, 1.3d, 1.25d, 1.1d, 0.9d, 0.7d, 0.5d, 0.4d, 0.2d, 0.1d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.36d, 0.36d, 0.32d, 0.32d, 0.3d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
        this.P6 = new int[]{65, 75, 85, 95, 105, 115, 125, 135, 145, 155, 165, 175, 185, 195, 205, 215, 225, 235, 240, i.a.Theme_preferenceFragmentStyle, 250, 255, 260, 265, i.a.Theme_findOnPagePreviousDrawable, 275, BluetoothClass.Device.COMPUTER_WEARABLE, 285, 290, 295, 300, 305, 310, 315, 320, 325};
        this.Q6 = 0;
        this.R6 = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -6, -9, -12, -15, -18, -21, -145};
        this.S6 = new int[]{-145, -21, -18, -15, -12, -10, -8, -6, -4, -2, 0};
        this.T6 = new int[]{-10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        this.U6 = new int[]{20, 68, 86, 108, 134, 172, 214, 260};
        this.V6 = new double[]{0.0d, 2.0d, 4.0d, 5.5d, 6.5d, 7.5d, 8.0d, 8.5d, 9.0d, 9.5d, 10.0d};
        this.W6 = new int[]{100, 150, 200, 250, 300, MediaProperties.HEIGHT_360, 420, 500, CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, MediaProperties.HEIGHT_720, 850, 1000, 1200, 1400, 1600, BluetoothClass.Device.WEARABLE_PAGER, 2100, 2500, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 3500, 4000};
        this.X6 = new int[]{-145, -80, -48, -32, -25, -21, -18, -16, -14, -12, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0};
        this.Y6 = 1.0d;
        this.Z6 = new int[]{20, 10, 32, 24, 10, 32, 29, 10, 32, 36, 10, 32, 44, 10, 32, 54, 10, 32, 66, 10, 32, 81, 10, 32, 100, 10, 32, 120, 10, 32, 140, 10, 32, 170, 10, 32, 210, 10, 32, 260, 10, 32, 320, 10, 32, 390, 10, 32, 470, 10, 32, 570, 10, 32, 700, 10, 32, 850, 10, 32, 1000, 10, 32, 1260, 10, 32, 1540, 10, 32, 1900, 10, 32, 2300, 10, 32, 2800, 10, 32, 3400, 10, 32, 4100, 10, 32, 5000, 10, 32, 6100, 10, 32, 7500, 10, 32, 9000, 10, 32, 11000, 10, 32, 14000, 10, 32, 17000, 10, 32, Window.PROGRESS_SECONDARY_START, 10, 32};
        int[] iArr = {20, 10, 32, 24, 10, 32, 29, 10, 32, 36, 10, 32, 44, 10, 32, 54, 10, 32, 66, 10, 32, 81, 10, 32, 100, 10, 32, 120, 10, 32, 140, 10, 32, 170, 10, 32, 210, 10, 32, 260, 10, 32, 320, 10, 32, 390, 10, 32, 470, 10, 32, 570, 10, 32, 700, 10, 32, 850, 10, 32, 1000, 10, 32, 1260, 10, 32, 1540, 10, 32, 1900, 10, 32, 2300, 10, 32, 2800, 10, 32, 3400, 10, 32, 4100, 10, 32, 5000, 10, 32, 6100, 10, 32, 7500, 10, 32, 9000, 10, 32, 11000, 10, 32, 14000, 10, 32, 17000, 10, 32, Window.PROGRESS_SECONDARY_START, 10, 32};
        this.a7 = iArr;
        int[] iArr2 = {20, 14, 32, 24, 14, 32, 29, 14, 32, 36, 14, 32, 44, 14, 32, 54, 14, 32, 66, 14, 32, 81, 13, 32, 100, 13, 32, 120, 12, 32, 140, 11, 32, 170, 11, 32, 210, 10, 32, 260, 9, 32, 320, 9, 32, 390, 8, 32, 470, 7, 32, 570, 7, 32, 700, 7, 32, 850, 7, 32, 1000, 7, 32, 1260, 8, 32, 1540, 9, 32, 1900, 11, 32, 2300, 9, 32, 2800, 11, 32, 3400, 12, 32, 4100, 12, 32, 5000, 13, 32, 6100, 13, 32, 7500, 14, 32, 9000, 14, 32, 11000, 14, 32, 14000, 14, 32, 17000, 14, 32, Window.PROGRESS_SECONDARY_START, 14, 32};
        this.b7 = iArr2;
        int[] iArr3 = {20, 6, 32, 24, 6, 32, 29, 6, 32, 36, 6, 32, 44, 6, 32, 54, 6, 32, 66, 6, 32, 81, 6, 32, 100, 7, 32, 120, 8, 32, 140, 9, 32, 170, 9, 32, 210, 10, 32, 260, 11, 32, 320, 11, 32, 390, 12, 32, 470, 12, 32, 570, 12, 32, 700, 12, 32, 850, 12, 32, 1000, 11, 32, 1260, 11, 32, 1540, 11, 32, 1900, 12, 32, 2300, 12, 32, 2800, 12, 32, 3400, 13, 32, 4100, 11, 32, 5000, 10, 32, 6100, 10, 32, 7500, 10, 32, 9000, 10, 32, 11000, 10, 32, 14000, 10, 32, 17000, 10, 32, Window.PROGRESS_SECONDARY_START, 10, 32};
        this.c7 = iArr3;
        int[] iArr4 = {20, 14, 32, 24, 14, 32, 29, 14, 32, 36, 14, 32, 44, 14, 32, 54, 14, 32, 66, 14, 32, 81, 14, 32, 100, 14, 32, 120, 13, 32, 140, 13, 32, 170, 12, 32, 210, 11, 32, 260, 11, 32, 320, 10, 32, 390, 9, 32, 470, 9, 32, 570, 11, 32, 700, 11, 32, 850, 11, 32, 1000, 11, 32, 1260, 10, 32, 1540, 9, 32, 1900, 9, 32, 2300, 9, 32, 2800, 8, 32, 3400, 7, 32, 4100, 7, 32, 5000, 7, 32, 6100, 7, 32, 7500, 7, 32, 9000, 6, 32, 11000, 6, 32, 14000, 6, 32, 17000, 6, 32, Window.PROGRESS_SECONDARY_START, 6, 32};
        this.d7 = iArr4;
        int[] iArr5 = {20, 11, 32, 24, 11, 32, 29, 11, 32, 36, 11, 32, 44, 12, 32, 54, 12, 32, 66, 12, 32, 81, 12, 32, 100, 13, 32, 120, 14, 32, 140, 14, 32, 170, 14, 32, 210, 14, 32, 260, 14, 32, 320, 14, 32, 390, 14, 32, 470, 14, 32, 570, 14, 32, 700, 14, 32, 850, 14, 32, 1000, 14, 32, 1260, 14, 32, 1540, 13, 32, 1900, 13, 32, 2300, 12, 32, 2800, 12, 32, 3400, 12, 32, 4100, 11, 32, 5000, 11, 32, 6100, 12, 32, 7500, 11, 32, 9000, 11, 32, 11000, 10, 32, 14000, 10, 32, 17000, 11, 32, Window.PROGRESS_SECONDARY_START, 11, 32};
        this.e7 = iArr5;
        int[] iArr6 = {20, 14, 32, 24, 14, 32, 29, 14, 32, 36, 14, 32, 44, 14, 32, 54, 14, 32, 66, 14, 32, 81, 14, 32, 100, 14, 32, 120, 14, 32, 140, 13, 32, 170, 13, 32, 210, 13, 32, 260, 13, 32, 320, 13, 32, 390, 13, 32, 470, 14, 32, 570, 14, 32, 700, 13, 32, 850, 13, 32, 1000, 13, 32, 1260, 12, 32, 1540, 11, 32, 1900, 11, 32, 2300, 11, 32, 2800, 11, 32, 3400, 11, 32, 4100, 11, 32, 5000, 10, 32, 6100, 10, 32, 7500, 10, 32, 9000, 9, 32, 11000, 9, 32, 14000, 9, 32, 17000, 9, 32, Window.PROGRESS_SECONDARY_START, 9, 32};
        this.f7 = iArr6;
        int[] iArr7 = {20, 13, 32, 24, 13, 32, 29, 13, 32, 36, 13, 32, 44, 12, 32, 54, 12, 32, 66, 11, 32, 81, 11, 32, 100, 10, 32, 120, 8, 32, 140, 7, 32, 170, 7, 32, 210, 6, 32, 260, 7, 32, 320, 8, 32, 390, 9, 32, 470, 10, 32, 570, 10, 32, 700, 10, 32, 850, 10, 32, 1000, 10, 32, 1260, 10, 32, 1540, 10, 32, 1900, 11, 32, 2300, 11, 32, 2800, 11, 32, 3400, 11, 32, 4100, 11, 32, 5000, 11, 32, 6100, 12, 32, 7500, 13, 32, 9000, 13, 32, 11000, 14, 32, 14000, 14, 32, 17000, 14, 32, Window.PROGRESS_SECONDARY_START, 14, 32};
        this.g7 = iArr7;
        int[] iArr8 = {20, 10, 32, 24, 10, 32, 29, 10, 32, 36, 10, 32, 44, 10, 32, 54, 10, 32, 66, 11, 32, 81, 12, 32, 100, 12, 32, 120, 12, 32, 140, 13, 32, 170, 13, 32, 210, 13, 32, 260, 13, 32, 320, 14, 32, 390, 14, 32, 470, 14, 32, 570, 14, 32, 700, 14, 32, 850, 14, 32, 1000, 14, 32, 1260, 14, 32, 1540, 14, 32, 1900, 14, 32, 2300, 14, 32, 2800, 14, 32, 3400, 14, 32, 4100, 14, 32, 5000, 14, 32, 6100, 14, 32, 7500, 13, 32, 9000, 13, 32, 11000, 13, 32, 14000, 13, 32, 17000, 13, 32, Window.PROGRESS_SECONDARY_START, 13, 32};
        this.h7 = iArr8;
        this.i7 = null;
        this.j7 = 32;
        this.k7 = 200;
        this.l7 = 250;
        this.m7 = 20;
        this.n7 = null;
        this.o7 = true;
        this.p7 = false;
        this.q7 = new int[]{8, 8, 8, 8, 8, 8};
        this.r7 = new int[]{-30, 2, 9};
        this.s7 = new int[4];
        this.t7 = new int[]{25, 12, 12, 0, 0, 0};
        this.u7 = new int[]{0, 0};
        this.v7 = new int[]{0, 0};
        this.w7 = new int[]{20, 20, 20, 10, 12};
        this.x7 = new int[]{50, 50};
        this.y7 = 0;
        this.z7 = 1;
        this.A7 = 26;
        this.B7 = 0;
        this.C7 = 9;
        this.D7 = 9;
        this.E7 = new int[]{-145, -49, -24, -14, -9, -8, -7, -6, -5, -4, -3};
        this.F7 = new int[]{-145, -61, -36, -26, -21, -20, -19, -18, -17, -16, -15};
        this.G7 = new int[]{5, 8, 11, 15, 20, 25, 30, 35, 40, 45, 50};
        this.H7 = new int[]{0, 0, 5, 10, 15, 25, 35};
        this.I7 = new int[]{10, 10, 10, 10, 10, 10, 10};
        this.J7 = new int[]{0, 0, 0, 0, 0, 0, 0};
        this.K7 = new int[]{0, 0, 0, 0, 0, 0, 0};
        this.L7 = new int[]{504, BluetoothClass.Device.PHONE_SMART, 390, 410, 313, 333, 457, 477};
        this.M7 = 0;
        this.N7 = 1;
        this.O7 = 2;
        this.P7 = 3;
        this.Q7 = 1;
        this.R7 = new int[]{21, 6, 8, 12, 16, 20};
        this.S7 = new int[]{21, 5, 7, 11, 15, 19};
        this.T7 = new int[]{150, 0, 50, 0};
        this.U7 = new int[]{20, 0, 200, 0};
        this.V7 = new int[]{20, 0, 200, 0};
        this.W7 = new int[]{20, 0, 250, 0};
        this.X7 = new int[]{150, 0, 50, 0, 20, 0, 200, 0, 20, 0, 200, 0, 20, 0, 250, 0};
        this.Y7 = true;
        this.Z7 = 0;
        this.a8 = 1;
        this.b8 = 0;
        this.c8 = 1;
        this.d8 = 2;
        this.e8 = new int[]{40, 40, 40, 40, 40, 1, 1, 1, 40, 40, 40, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0};
        this.f8 = new int[]{40, 40};
        this.g8 = new int[]{40, 40, 40, 1, 1, 1};
        this.h8 = new int[]{40, 40, 40, 1, 1, 1};
        this.i8 = new int[]{1, 1, 1, 1, 0, 0, 0};
        this.j8 = 0;
        this.k8 = 0;
        this.l8 = false;
        this.m8 = false;
        this.n8 = false;
        this.o8 = false;
        this.p8 = new a();
        this.q8 = new Handler();
        this.r8 = new b();
        this.s8 = true;
        this.t8 = 1;
        this.u8 = new double[]{-145.0d, -60.0d, -50.0d, -46.0d, -43.0d, -40.0d, -37.0d, -34.0d, -31.0d, -28.0d, -25.0d};
        this.v8 = 6;
        this.w8 = 4129;
        this.x8 = true;
        this.y8 = new int[]{443, 433, MediaProperties.HEIGHT_360, 353, 544, Downloads.Impl.STATUS_TOO_MANY_REDIRECTS};
        this.z8 = 0;
        this.A8 = 100;
        this.B8 = 50;
        this.C8 = 0;
        this.D8 = 1;
        this.E8 = 2;
        this.F8 = 3;
        this.G8 = 4;
        this.H8 = 5;
        this.I8 = 6;
        this.J8 = 7;
        this.K8 = 8;
        this.L8 = 9;
        this.M8 = 10;
        this.N8 = 11;
        this.O8 = 12;
        this.P8 = 13;
        this.Q8 = 14;
        this.R8 = 15;
        this.S8 = 16;
        this.T8 = 17;
        this.U8 = 18;
        this.V8 = 19;
        this.W8 = 20;
        this.X8 = new int[]{20, 24, 29, 36, 45, 53, 65, 80, 100, 120, 140, 170, 210, 260, 320, 390, 470, 570, 700, 850, 1000, 1300, 1600, 1900, 2300, 2800, 3400, 4100, 5000, 6100, 7500, 9000, 11000, 14000, 17000, Window.PROGRESS_SECONDARY_START};
        this.Y8 = new l();
        this.Z8 = 0;
        this.a9 = 1;
        this.b9 = 2;
        this.c9 = 0;
        this.d9 = 1;
        this.e9 = 2;
        this.f9 = 3;
        this.g9 = 4;
        this.h9 = 5;
        this.i9 = 6;
        this.j9 = 7;
        this.k9 = 0;
        this.l9 = 1;
        synchronized (this.f15059c0) {
            Z0(0, this.Z6);
            Z0(1, iArr);
            Z0(2, iArr2);
            Z0(3, iArr3);
            Z0(4, iArr4);
            Z0(5, iArr5);
            Z0(6, iArr6);
            Z0(7, iArr7);
            Z0(8, iArr8);
            x(this.M6);
            this.n7 = (AudioManager) App.c().getSystemService(Context.AUDIO_SERVICE);
            this.i7 = nVar;
        }
    }

    @Override // module.sound.AudioDevice
    public void A1(int i2, boolean z2) {
        if (i2 < 0 || i2 >= AudioDevice.G0.length) {
            return;
        }
        Log.e("C7738N", "=========================volume : " + i2 + " force:" + z2);
        B1(i2, z2);
        if (z2 || i2 != this.f15066g) {
            if (i2 != this.f15066g) {
                this.f15066g = i2;
            }
            if (this.f15064f) {
                w2();
            }
        }
    }

    public final void A2(int i2) {
        this.s8 = i2 == 1;
        z2();
        G0(AudioDevice.STORE.OPTICAL_DIRECT, i2);
        y0.h.s0(85, i2);
    }

    @Override // module.sound.AudioDevice
    public boolean B() {
        if (u0.b.q4 == 0 || u0.b.f17315f == 0 || u0.b.f17301a0 == 0 || this.x8) {
            return false;
        }
        Log.e("alex", "dsp crc error! initOk:" + this.x8);
        return !this.x8;
    }

    @Override // module.sound.AudioDevice
    public void B0(int i2, int i3, int i4) {
        int i5;
        if (i2 == 65536) {
            i5 = 384;
        } else {
            i5 = i2 == 131072 ? 307 : -1;
        }
        D1(i5, this.U6[i3], i4);
        if (i3 == 0 || i4 == 0) {
            c2(1, i5 != 307 ? 389 : 312, 0);
        } else {
            if (i3 <= 0 || i4 <= 0) {
                return;
            }
            c2(1, i5 != 307 ? 389 : 312, 1);
        }
    }

    public final void B2(int i2) {
        int iMax = Math.max(0, Math.min(i2, 2));
        this.t8 = iMax;
        AudioDevice.STORE store = AudioDevice.STORE.OPTICAL_TYPE;
        G0(store, iMax);
        this.f15092t.e(store.ordinal());
        y0.h.s0(90, iMax);
    }

    @Override // module.sound.AudioDevice
    public void C0(int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        int iMax = Math.max(0, Math.min(i3, this.U6.length));
        int i6 = -1;
        if (i2 == 65536) {
            i6 = 384;
            int[] iArr = this.u7;
            z2 = iArr[0] != iMax;
            i5 = iArr[0];
            iArr[0] = iMax;
            i4 = iArr[1];
        } else if (i2 == 131072) {
            int[] iArr2 = this.v7;
            z2 = iArr2[0] != iMax;
            int i7 = iArr2[0];
            iArr2[0] = iMax;
            i5 = i7;
            i4 = iArr2[1];
            i6 = 307;
        } else {
            z2 = false;
            iMax = -1;
            i4 = -1;
            i5 = -1;
        }
        if (i6 >= 0) {
            D1(i6, this.U6[iMax], i4);
            if ((i5 > 0 && iMax == 0) || i4 == 0) {
                c2(1, i6 != 307 ? 389 : 312, 0);
            } else if (i5 == 0 && iMax > 0) {
                c2(1, i6 != 307 ? 389 : 312, 1);
            }
            if (z2) {
                super.C0(i2, iMax);
                if (this.z8 != 0) {
                    if ((i2 != 65536 || this.u7[0] == 0) && (i2 != 131072 || this.v7[0] == 0)) {
                        return;
                    }
                    k1(0);
                }
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void C1(int i2) {
        if (this.Q != i2 || this.R) {
            this.R = false;
            this.Q = i2;
            Log.e("C7738N", "=========================writeVolume : " + i2);
            d2((double) (((float) i2) / 10.0f));
        }
    }

    public void C2() {
        if (this.u7[0] != 0) {
            C0(65536, 0);
        }
        if (this.v7[0] != 0) {
            C0(131072, 0);
        }
        if (this.u7[1] != 0) {
            D0(65536, 0);
        }
        if (this.v7[1] != 0) {
            D0(131072, 0);
        }
    }

    @Override // module.sound.AudioDevice
    public void D(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 90) {
            if (s0.h(iArr, 0)) {
                B2(iArr[0]);
            }
            return;
        }
        if (i2 == 93) {
            if (s0.h(iArr, 0)) {
                l2(iArr[0]);
                return;
            }
            return;
        }
        switch (i2) {
            case 61:
                s0.h(iArr, 0);
                break;
            case 62:
                s0.h(iArr, 2);
                break;
            case 63:
                if (s0.h(iArr, 1)) {
                    E2(iArr[0], iArr[1]);
                }
                break;
            default:
                switch (i2) {
                    case 68:
                        if (s0.h(iArr, 1)) {
                            E1(iArr[0], iArr[1]);
                        }
                        break;
                    case 69:
                        if (s0.h(iArr, 1)) {
                            W1(iArr[0], iArr[1]);
                        }
                        break;
                    case 70:
                        if (s0.h(iArr, 1)) {
                            G2(iArr[0], iArr[1]);
                        }
                        break;
                    case 71:
                        if (s0.h(iArr, 0)) {
                            H2(iArr[0]);
                        }
                        break;
                    default:
                        switch (i2) {
                            case 83:
                                if (s0.h(iArr, 0)) {
                                    p2(iArr[0]);
                                }
                                break;
                            case 84:
                                if (s0.h(iArr, 1)) {
                                    q2(iArr[0], iArr[1]);
                                }
                                break;
                            case 85:
                                if (s0.h(iArr, 0)) {
                                    A2(iArr[0]);
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // module.sound.AudioDevice
    public void D0(int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        int iMax = Math.max(0, Math.min(i3, 12));
        int i6 = -1;
        if (i2 == 65536) {
            i6 = 384;
            int[] iArr = this.u7;
            z2 = iArr[1] != iMax;
            i5 = iArr[0];
            int i7 = iArr[1];
            iArr[1] = iMax;
            i4 = i7;
        } else if (i2 == 131072) {
            int[] iArr2 = this.v7;
            z2 = iArr2[1] != iMax;
            i4 = iArr2[1];
            iArr2[1] = iMax;
            i5 = iArr2[0];
            i6 = 307;
        } else {
            z2 = false;
            iMax = -1;
            i4 = -1;
            i5 = -1;
        }
        if (i6 >= 0) {
            D1(i6, this.U6[i5], iMax);
            if (z2) {
                if ((i4 > 0 && iMax == 0) || i5 == 0) {
                    c2(1, i6 != 307 ? 389 : 312, 0);
                } else if (i4 == 0 && iMax > 0) {
                    c2(1, i6 != 307 ? 389 : 312, 1);
                }
                super.D0(i2, iMax);
                if (this.z8 != 0) {
                    if ((i2 != 65536 || this.u7[1] == 0) && (i2 != 131072 || this.v7[1] == 0)) {
                        return;
                    }
                    k1(0);
                }
            }
        }
    }

    public void D1(int i2, int i3, double d2) {
        f fVar = new f();
        synchronized (this) {
            f2(1, 132, i2, fVar.a(0, 4, i3, 1.0d, d2, 1));
        }
    }

    public final void D2() {
        int i2;
        int i3;
        e eVar = new e();
        int i4 = this.A7;
        if (s0.l("persist.fyt.ui.txz", false) && SystemProperties.getBoolean("sys.lsec.dmicMono", false)) {
            i4 = this.A7 - 10;
        }
        Log.e("dspmic", "micGain: " + i4);
        int iA = o0.a(i4, -30, 36);
        synchronized (this) {
            int i5 = 12;
            if (iA > 24) {
                i2 = iA - 24;
                i3 = 12;
            } else if (iA > 12) {
                i3 = iA - 12;
                i2 = 0;
            } else {
                i5 = iA;
                i2 = 0;
                i3 = 0;
            }
            f2(0, 128, 448, new int[]{eVar.a(i2)});
            f2(0, 128, 442, new int[]{eVar.a(i3)});
            f2(0, 128, 353, new int[]{eVar.a(i5)});
        }
    }

    @Override // module.sound.AudioDevice
    public int E(int i2) {
        int iJ = J(i2);
        int i3 = this.f15063e0.get();
        if (i3 <= 60 || iJ <= i2) {
            return 0;
        }
        if (i3 >= 120) {
            int[] iArr = AudioDevice.G0;
            return iArr[iJ] - iArr[i2];
        }
        int[] iArr2 = AudioDevice.G0;
        return (int) ((((double) (iArr2[iJ] - iArr2[i2])) * s0.w(((((double) (i3 - 60)) * 14.0d) / 60.0d) + 1.0d, 15.0d)) + 0.5d);
    }

    public void E1(int i2, int i3) {
        int i4 = i3;
        if (i2 >= 0 || i2 < this.w7.length) {
            new j();
            int[] iArr = new int[16];
            int[] iArr2 = new int[8];
            c cVar = new c();
            synchronized (this) {
                try {
                    switch (i2) {
                        case 0:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr3 = this.f8;
                            if (iArr3[0] != i4) {
                                iArr3[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_SRS, this.f8);
                            }
                            double dS2 = s2(i4);
                            f2(1, 128, 53, new int[]{cVar.a(dS2)});
                            a.f.p().t(LogType.AUDIO, String.format(" MixCenter2Rear-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS2)));
                            break;
                        case 1:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr4 = this.f8;
                            if (iArr4[1] != i4) {
                                iArr4[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_SRS, this.f8);
                            }
                            double dS3 = s2(i4);
                            f2(1, 128, 54, new int[]{cVar.a(dS3)});
                            a.f.p().t(LogType.AUDIO, String.format(" MixFront2Rear-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS3)));
                            break;
                        case 2:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr5 = this.g8;
                            if (iArr5[0] != i4) {
                                iArr5[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.g8);
                            }
                            double dS4 = s2(i4);
                            f2(1, 128, 69, new int[]{cVar.a(dS4)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusCenterLevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS4)));
                            break;
                        case 3:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr6 = this.g8;
                            if (iArr6[1] != i4) {
                                iArr6[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.g8);
                            }
                            double dS5 = s2(i4);
                            f2(1, 128, 87, new int[]{cVar.a(dS5)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusFrontlevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS5)));
                            break;
                        case 4:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr7 = this.g8;
                            if (iArr7[2] != i4) {
                                iArr7[2] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.g8);
                            }
                            double dS6 = s2(i4);
                            f2(1, 128, 103, new int[]{cVar.a(dS6)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusRearlevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS6)));
                            break;
                        case 8:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr8 = this.h8;
                            if (iArr8[0] != i4) {
                                iArr8[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.h8);
                            }
                            double dS7 = s2(i4);
                            f2(1, 128, 180, new int[]{cVar.a(dS7)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassRearControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS7)));
                            break;
                        case 9:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr9 = this.h8;
                            if (iArr9[1] != i4) {
                                iArr9[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.h8);
                            }
                            double dS8 = s2(i4);
                            f2(1, 128, 181, new int[]{cVar.a(dS8)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassFrontControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS8)));
                            break;
                        case 10:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr10 = this.h8;
                            if (iArr10[2] != i4) {
                                iArr10[2] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.h8);
                            }
                            double dS9 = s2(i4);
                            f2(1, 128, 182, new int[]{cVar.a(dS9)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassSubwooferControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dS9)));
                            break;
                        case 14:
                            int[] iArr11 = this.i8;
                            if (iArr11[0] != i4) {
                                iArr11[0] = i4;
                                y0.h.s0(68, i2, i4);
                                AudioDevice.STORE store = AudioDevice.STORE.CSAUTO_OTHERS;
                                H0(store, this.i8);
                                this.f15092t.e(store.ordinal());
                            }
                            n2(this.f15086q);
                            k2(i4);
                            break;
                        case 15:
                            int[] iArr12 = this.i8;
                            if (iArr12[1] != i4) {
                                iArr12[1] = i4;
                                y0.h.s0(68, i2, i4);
                                AudioDevice.STORE store2 = AudioDevice.STORE.CSAUTO_OTHERS;
                                H0(store2, this.i8);
                                this.f15092t.e(store2.ordinal());
                            }
                            y2(true);
                            if (i4 == 2) {
                                f2(1, 128, 305, new int[]{cVar.b(2)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelCinema 模式--- ", new Object[0]));
                            } else if (i4 == 1) {
                                f2(1, 128, 305, new int[]{cVar.b(1)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelMusic 模式--- ", new Object[0]));
                            } else {
                                f2(1, 128, 305, new int[]{cVar.b(0)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelMono 模式--- ", new Object[0]));
                            }
                            y2(false);
                            break;
                        case 17:
                            int[] iArr13 = this.i8;
                            if (iArr13[3] != i4) {
                                iArr13[3] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_OTHERS, this.i8);
                            }
                            y2(true);
                            if (i4 == 0) {
                                f2(1, 128, 72, new int[]{cVar.c(0)});
                                a.f.p().t(LogType.AUDIO, String.format(" Phantom OFF  模式---", new Object[0]));
                            } else {
                                f2(1, 128, 72, new int[]{cVar.c(1)});
                                a.f.p().t(LogType.AUDIO, String.format(" Phantom ON  模式---", new Object[0]));
                            }
                            y2(false);
                            break;
                        case 18:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr14 = this.i8;
                                if (iArr14[4] != i4) {
                                    iArr14[4] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.i8);
                                }
                                int[] iArrD = cVar.d(i4);
                                if (iArrD != null) {
                                    System.arraycopy(iArrD, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD, 16, iArr2, 0, 8);
                                    f2(1, 143, 106, iArr);
                                    f2(1, 135, 122, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassSubwooferSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                        case 19:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr15 = this.i8;
                                if (iArr15[5] != i4) {
                                    iArr15[5] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.i8);
                                }
                                int[] iArrD2 = cVar.d(i4);
                                if (iArrD2 != null) {
                                    System.arraycopy(iArrD2, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD2, 16, iArr2, 0, 8);
                                    f2(1, 143, 130, iArr);
                                    f2(1, 135, 146, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassFrontSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                        case 20:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr16 = this.i8;
                                if (iArr16[6] != i4) {
                                    iArr16[6] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.i8);
                                }
                                int[] iArrD3 = cVar.d(i4);
                                if (iArrD3 != null) {
                                    System.arraycopy(iArrD3, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD3, 16, iArr2, 0, 8);
                                    f2(1, 143, 154, iArr);
                                    f2(1, 135, 170, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassRearSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void E2(int i2, int i3) {
        if (i2 >= 0 || i2 < this.w7.length) {
            int iMax = Math.max(0, Math.min(i3, this.X6.length));
            if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                int[] iArr = this.w7;
                if (iArr[i2] != iMax) {
                    iArr[i2] = iMax;
                    y0.h.s0(63, i2, iMax);
                    H0(AudioDevice.STORE.STEREO_PAEAM, this.w7);
                }
                int i4 = !this.p7 ? 1 : 0;
                int[] iArr2 = this.X6;
                int[] iArr3 = this.w7;
                Z1(i4, 0.0d, iArr2[iArr3[0]], iArr2[iArr3[1]], iArr2[iArr3[2]], iArr3[3] / 10.0f, this.W6[iArr3[4]]);
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void F() {
        CHANNEL channel = CHANNEL.IN1;
        L0(0, channel.f15725a);
        L0(1, CHANNEL.IN2.f15725a);
        CHANNEL channel2 = CHANNEL.IN4;
        L0(2, channel2.f15725a);
        L0(3, channel2.f15725a);
        CHANNEL channel3 = CHANNEL.IN3;
        L0(4, channel3.f15725a);
        CHANNEL channel4 = CHANNEL.IN5;
        L0(5, channel4.f15725a);
        L0(6, channel4.f15725a);
        L0(7, channel.f15725a);
        L0(8, channel.f15725a);
        L0(9, channel.f15725a);
        L0(10, channel.f15725a);
        L0(11, channel3.f15725a);
        L0(12, channel3.f15725a);
        L0(13, channel3.f15725a);
        L0(14, channel.f15725a);
        L0(15, channel.f15725a);
        L0(16, channel.f15725a);
    }

    public void F1(int i2) {
        int i3;
        j jVar = new j();
        synchronized (this) {
            if (i2 == CHANNEL.IN4.f15725a) {
                f2(0, 128, 0, new int[]{jVar.a(1)});
            } else {
                f2(0, 128, 0, new int[]{jVar.a(0)});
            }
        }
        byte bU1 = (byte) (((byte) U1(102)) & 252);
        if (i2 == CHANNEL.IN1.f15725a) {
            i3 = bU1 | 3;
        } else if (i2 == CHANNEL.IN2.f15725a) {
            i3 = bU1 | 1;
        } else if (i2 == CHANNEL.IN3.f15725a) {
            i3 = bU1 | 2;
        } else {
            int i4 = CHANNEL.IN5.f15725a;
            i3 = bU1 | 3;
        }
        h2(102, (byte) i3);
    }

    public void F2(int i2, int i3) {
        int i4;
        switch (i2) {
            case 65536:
                i4 = 4;
                break;
            case 69632:
                i4 = 0;
                break;
            case 73728:
                i4 = 1;
                break;
            case 131072:
                i4 = 5;
                break;
            case 135168:
                i4 = 2;
                break;
            case 139264:
                i4 = 3;
                break;
            default:
                i4 = -1;
                break;
        }
        if (i4 >= 0) {
            b2(i4, i3);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r21v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 'this'  ??, new type: module.sound.C7738NOR7870
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r21v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 'this'  ??, new type: module.sound.C7738NOR7870
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r21v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 'this'  ??, new type: module.sound.C7738NOR7870
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r21v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 'this'  ??, new type: module.sound.C7738NOR7870
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 'this'  module.sound.C7738NOR7870, new type: module.sound.C7738NOR7870
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    @Override // module.sound.AudioDevice
    public void G(int i2) {
        super.G(i2);
        if (i2 == 1) {
            this.f15092t.v(AudioDevice.STORE.CUSTOMS_EQ_MODE1.ordinal());
            this.f15092t.v(AudioDevice.STORE.CUSTOMS_EQ_MODE2.ordinal());
            this.f15092t.v(AudioDevice.STORE.MODE.ordinal());
            this.f15092t.v(AudioDevice.STORE.TYPE.ordinal());
            this.f15074k = -1;
            C();
            n0();
            h(1);
            return;
        }
        if (i2 == 2) {
            y0.h.p(8, 8);
            a1(65536, 16);
            return;
        }
        if (i2 == 3) {
            this.f15092t.v(AudioDevice.STORE.SURRLEVEL.ordinal());
            this.f15092t.v(AudioDevice.STORE.SURR_FIELD.ordinal());
            H2(0);
            j1(65536, 0);
            j1(131072, 0);
            return;
        }
        if (i2 == 4) {
            this.f15092t.v(AudioDevice.STORE.P2BASSON.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BFFREQ.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BRFREQ.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BFGAIN.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BRGAIN.ordinal());
            C0(65536, 0);
            C0(131072, 0);
            D0(65536, 0);
            D0(131072, 0);
            y0.h.n0(a.i.k("ro.fyt.subwoof", y0.f.W0));
            return;
        }
        if (i2 == 6) {
            h0 h0Var = this.f15092t;
            AudioDevice.STORE store = AudioDevice.STORE.STEREO_PAEAM;
            h0Var.v(store.ordinal());
            int[] iArr = this.w7;
            iArr[0] = 20;
            iArr[1] = 20;
            iArr[2] = 20;
            iArr[3] = 10;
            iArr[4] = 12;
            y0.h.s0(63, 0, 20);
            y0.h.s0(63, 1, 20);
            y0.h.s0(63, 2, 20);
            y0.h.s0(63, 3, 10);
            y0.h.s0(63, 4, 12);
            H0(store, this.w7);
            this.p7 = false;
            y2(true);
            if (!this.p7) {
                int[] iArr2 = this.X6;
                int[] iArr3 = this.w7;
                Z1(0, 0.0d, iArr2[iArr3[0]], iArr2[iArr3[1]], iArr2[iArr3[2]], iArr3[3] / 10.0f, this.W6[iArr3[4]]);
            }
            int i3 = !this.p7 ? 1 : 0;
            int[] iArr4 = this.X6;
            int[] iArr5 = this.w7;
            Z1(i3, 0.0d, iArr4[iArr5[r10]], iArr4[iArr5[1]], iArr4[iArr5[2]], iArr5[3] / 10.0f, this.W6[iArr5[4]]);
            y2(r10);
            boolean z2 = this.p7;
            G0(AudioDevice.STORE.SURRON, z2 ? 1 : 0);
            y0.h.s0(32, z2 ? 1 : 0);
            return;
        }
        if (i2 == 11) {
            p2(1);
            x2(true);
            int i4 = 0;
            while (true) {
                int[] iArr6 = this.X7;
                if (i4 >= iArr6.length) {
                    x2(false);
                    return;
                } else {
                    q2(i4, iArr6[i4]);
                    i4++;
                }
            }
        } else if (i2 == 8) {
            this.f15092t.v(AudioDevice.STORE.CSAUTO_SRS.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_FOC.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_TRUBASS.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_OTHERS.ordinal());
            x2(true);
            int i5 = SystemProperties.getBoolean("sys.lsec.dts_default_close", false) ? 0 : this.e8[14];
            int i6 = SystemProperties.getBoolean("sys.lsec.phantom_default_close", false) ? 0 : this.e8[17];
            int i7 = 0;
            while (true) {
                int[] iArr7 = this.e8;
                if (i7 >= iArr7.length) {
                    x2(false);
                    return;
                }
                if (i7 == 14) {
                    E1(i7, i5);
                } else if (i7 == 17) {
                    E1(i7, i6);
                } else {
                    E1(i7, iArr7[i7]);
                }
                i7++;
            }
        } else {
            if (i2 != 9) {
                return;
            }
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_LVL.ordinal());
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_PHASE.ordinal());
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_TAP.ordinal());
            k1(0);
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int[] iArr8 = this.I7;
                if (i8 >= iArr8.length) {
                    break;
                }
                iArr8[i8] = 10;
                y0.h.s0(69, i9, iArr8[i8]);
                i9++;
                i8++;
            }
            int i10 = 0;
            while (true) {
                int[] iArr9 = this.J7;
                if (i10 >= iArr9.length) {
                    break;
                }
                if (i10 == 0) {
                    iArr9[i10] = 1;
                } else {
                    iArr9[i10] = 0;
                }
                y0.h.s0(69, i9, iArr9[i10]);
                i9++;
                i10++;
            }
            int i11 = 0;
            while (true) {
                int[] iArr10 = this.K7;
                if (i11 >= iArr10.length) {
                    return;
                }
                iArr10[i11] = 0;
                y0.h.s0(69, i9, iArr10[i11]);
                i9++;
                i11++;
            }
        }
    }

    public void G1(int i2) {
        int i3 = u0.b.D;
        if (j0(i3) == 1) {
            O1(1, this.V6[i2] - 10.0d);
            return;
        }
        if (i3 == 1) {
            O1(0, this.V6[i2] - 4.5d);
        } else if (i3 == 2 || i3 == 3) {
            O1(1, this.V6[i2] - 6.0d);
        } else {
            O1(0, this.V6[i2] - 9.0d);
        }
    }

    public void G2(int i2, int i3) {
        int i4 = i2;
        if (i4 > 100) {
            i4 = 50;
        }
        int i5 = i3 <= 100 ? i3 : 50;
        int[] iArr = this.x7;
        iArr[0] = i4;
        iArr[1] = i5;
        double d2 = i4;
        double d3 = i5;
        int iSqrt = (int) Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
        double d4 = 100 - i4;
        int iSqrt2 = (int) Math.sqrt(Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d));
        double d5 = 100 - i5;
        int iSqrt3 = (int) Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d5, 2.0d));
        int iSqrt4 = (int) Math.sqrt(Math.pow(d4, 2.0d) + Math.pow(d5, 2.0d));
        int i6 = iSqrt < iSqrt2 ? iSqrt : iSqrt2;
        int i7 = iSqrt3 < iSqrt4 ? iSqrt3 : iSqrt4;
        if (i6 >= i7) {
            i6 = i7;
        }
        int i8 = iSqrt - i6;
        int i9 = iSqrt2 - i6;
        int i10 = iSqrt3 - i6;
        int i11 = iSqrt4 - i6;
        int i12 = i8 > i9 ? i8 : i9;
        int i13 = i10 > i11 ? i10 : i11;
        if (i12 <= i13) {
            i12 = i13;
        }
        int i14 = ((i12 - i8) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i15 = ((i12 - i9) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i16 = ((i12 - i10) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i17 = ((i12 - i11) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        y2(true);
        j1(69632, i14);
        j1(73728, i15);
        j1(135168, i16);
        j1(139264, i17);
        y2(false);
        H0(AudioDevice.STORE.SURR_FIELD, this.x7);
        y0.h.s0(70, i4, i5);
    }

    public void H1(int i2) {
        if (i2 != 0) {
            P1(1);
        } else {
            P1(0);
        }
    }

    public void H2(int i2) {
        boolean z2 = pt.W != 0;
        if (i2 == 0) {
            if (z2) {
                G2(75, 25);
                return;
            } else {
                G2(25, 25);
                return;
            }
        }
        if (i2 == 1) {
            if (z2) {
                G2(25, 25);
                return;
            } else {
                G2(75, 25);
                return;
            }
        }
        if (i2 == 2) {
            G2(50, 75);
        } else if (i2 != 3) {
            G2(50, 50);
        } else {
            G2(50, 50);
        }
    }

    public void I1(int i2, int i3, int i4, double d2, double d3) {
        double d4;
        f fVar = new f();
        synchronized (this) {
            double dR2 = (this.i8[0] == 1 ? r2(d3) : d3) * 1.5d;
            if (this.m8 && this.i8[0] == 0) {
                if (dR2 <= 0.0d) {
                    d4 = this.O6[i2];
                } else if (dR2 <= 1.5d) {
                    d4 = this.O6[i2] / 2.0d;
                }
                dR2 += d4;
            }
            double dMax = Math.max(-15.0d, Math.min(dR2, 15.0d));
            int i5 = dMax == 0.0d ? 21 : 2;
            if (i3 == 1) {
                f2(0, 137, this.P6[i2], fVar.a(1, i5, i4, d2, dMax, 1));
            } else {
                f2(0, 132, this.P6[i2], fVar.a(0, i5, i4, d2, dMax, 1));
            }
        }
    }

    public void J1(boolean z2) {
        j jVar = new j();
        synchronized (this) {
            try {
                if (z2) {
                    f2(0, 128, 7, new int[]{jVar.a(1)});
                } else {
                    f2(0, 128, 7, new int[]{jVar.a(0)});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void K1() {
        V1(0, 0, 0, 0);
        a.i.a0(10L);
        N1();
        a.i.a0(10L);
        V1(1, 0, 0, 0);
        a.i.a0(10L);
        this.x8 = true;
        synchronized (this) {
            int iM1 = 0;
            for (int i2 = 0; i2 < 6; i2++) {
                try {
                    iM1 = L1();
                    if (iM1 == 1) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iM1 != 1) {
                this.x8 = false;
            }
            for (int i3 = 0; this.x8 && i3 < 6 && (iM1 = M1()) != 1; i3++) {
            }
            if (iM1 != 1) {
                this.x8 = false;
            }
        }
        a.i.a0(10L);
        V1(1, 1, 1, 1);
        a.i.a0(100L);
    }

    @Override // module.sound.AudioDevice
    public void L(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int[] iArr = this.f15086q;
        int i5 = i4 + 2;
        if (iArr.length <= i5) {
            return;
        }
        iArr[i4] = i3;
        int i6 = iArr[i4 + 1];
        if (i6 < this.T6.length) {
            m2(i2, iArr[i4], iArr[i5], i6);
        }
        super.L(i2, i3);
    }

    public synchronized int L1() {
        this.F6 = s0.A(App.c(), R.raw.akm7738_pram_table1_7870nor, 16);
        Log.e("alex", "Write 7870normal dmicmono");
        this.G6 = s0.A(App.c(), R.raw.akm7738_cram_table1_7870nor, 16);
        int iV2 = v2(o9, new int[]{184, 0, 0}, this.F6);
        int[] iArrS1 = S1(114, 0, 2);
        int iI2 = i2(new int[]{184, 0, 0}, this.F6);
        if (((iI2 >> 8) & 255) == (iArrS1[0] & 255) && (iI2 & 255) == (iArrS1[1] & 255)) {
            Log.e("alex", "Write AkmPramTable1 Crc pass.ret:" + iV2);
            int iV3 = v2(o9, new int[]{180, 0, 0}, this.G6);
            int[] iArrS2 = S1(114, 0, 2);
            int iI3 = i2(new int[]{180, 0, 0}, this.G6);
            if (((iI3 >> 8) & 255) == (iArrS2[0] & 255) && (iI3 & 255) == (iArrS2[1] & 255)) {
                Log.e("alex", "Write AkmCramTable1 Crc pass.ret:" + iV3);
                int iV4 = v2(o9, new int[]{178, 0, 0}, this.I6);
                int[] iArrS3 = S1(114, 0, 2);
                int iI4 = i2(new int[]{178, 0, 0}, this.I6);
                if (((iI4 >> 8) & 255) == (iArrS3[0] & 255) && (iI4 & 255) == (iArrS3[1] & 255)) {
                    Log.e("alex", "Write AkmOfregTable1 Crc pass.ret:" + iV4);
                    return 1;
                }
                Log.e("alex", "Write AkmOfregTable1 error--------!!!-----------ret:" + iV4);
                return 0;
            }
            Log.e("alex", "Write AkmCramTable1 error--------!!!-----------ret:" + iV3);
            return 0;
        }
        Log.e("alex", "Write AkmPramTable1 error--------!!!-----------ret:" + iV2);
        return 0;
    }

    @Override // module.sound.AudioDevice
    public void M(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int i5 = i4 + 1;
        int[] iArr = this.f15086q;
        if (iArr.length <= i5 + 1) {
            return;
        }
        iArr[i5] = i3;
        m2(i2, iArr[i4], iArr[i4 + 2], iArr[i5]);
        super.M(i2, i3);
    }

    public synchronized int M1() {
        this.F6 = s0.A(App.c(), R.raw.akm7738_pram_table2_7870nor, 16);
        this.G6 = s0.A(App.c(), R.raw.akm7738_cram_table2_7870nor, 16);
        int iV2 = v2(o9, new int[]{185, 0, 0}, this.F6);
        int[] iArrS1 = S1(114, 0, 2);
        int iI2 = i2(new int[]{185, 0, 0}, this.F6);
        if (((iI2 >> 8) & 255) == (iArrS1[0] & 255) && (iI2 & 255) == (iArrS1[1] & 255)) {
            Log.e("alex", "Write AkmPramTable2 Crc pass.ret:" + iV2);
            int iV3 = v2(o9, new int[]{181, 0, 0}, this.G6);
            int[] iArrS2 = S1(114, 0, 2);
            int iI3 = i2(new int[]{181, 0, 0}, this.G6);
            if (((iI3 >> 8) & 255) == (iArrS2[0] & 255) && (iI3 & 255) == (iArrS2[1] & 255)) {
                Log.e("alex", "Write AkmCramTable2 Crc pass.ret:" + iV3);
                int iV4 = v2(o9, new int[]{179, 0, 0}, this.H6);
                int[] iArrS3 = S1(114, 0, 2);
                int iI4 = i2(new int[]{179, 0, 0}, this.H6);
                if (((iI4 >> 8) & 255) == (iArrS3[0] & 255) && (iI4 & 255) == (iArrS3[1] & 255)) {
                    Log.e("alex", "Write AkmOfregTable2 Crc pass.ret:" + iV4);
                    return 1;
                }
                Log.e("alex", "Write AkmOfregTable2 Crc error--------!!!-----------ret:" + iV4);
                return 0;
            }
            Log.e("alex", "Write AkmCramTable2 Crc error--------!!!-----------ret:" + iV3);
            return 0;
        }
        Log.e("alex", "Write AkmPramTable2 Crc error--------!!!-----------ret:" + iV2);
        return 0;
    }

    @Override // module.sound.AudioDevice
    public void N0() {
        e eVar = new e();
        this.f15057b0 = Math.max(0, Math.min(this.f15057b0, 10));
        Log.e("alex", "beepVolume: " + this.f15057b0);
        synchronized (this) {
            f2(1, 128, 378, new int[]{eVar.a(this.u8[this.f15057b0])});
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    public void N1() {
        int i2;
        int i3 = 0;
        while (true) {
            int[] iArr = this.E6;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = iArr[i3];
            int i5 = 14;
            if (i4 == 1) {
                int i6 = this.t8;
                if (i6 == 1) {
                    i5 = 12;
                } else if (i6 == 2) {
                    i5 = 19;
                } else {
                    i5 = 7;
                }
            } else if (i4 != 14) {
                if (i4 == 79) {
                    i2 = k4.f16508b == 143 ? 48 : iArr[i3 + 1];
                } else if (i4 == 128) {
                    int i7 = this.t8;
                    if (i7 == 1) {
                        i5 = 10;
                    } else if (i7 != 2) {
                        i5 = 2;
                    }
                } else if (i4 == 133) {
                    i5 = iArr[i3 + 1] & (-32);
                } else if (i4 == 35) {
                    int i8 = SystemProperties.getInt("persist.blinkbt.qcc3031.ecnr.disable", 0);
                    Log.e("alex", "------btEcnrConfig:" + i8);
                    if (k4.f16508b == 143) {
                        i2 = 20;
                    } else {
                        i2 = i8 == 1 ? 32 : this.E6[i3 + 1];
                    }
                } else if (i4 != 36) {
                    i5 = iArr[i3 + 1];
                } else if (k4.f16508b == 143) {
                    i5 = 19;
                } else {
                    i2 = iArr[i3 + 1];
                }
                i5 = i2;
            } else {
                int i9 = this.t8;
                if (i9 == 1) {
                    i5 = 19;
                } else {
                    i5 = i9 == 2 ? 9 : 39;
                }
            }
            h2(this.E6[i3], i5);
            i3 += 2;
        }
    }

    @Override // module.sound.AudioDevice
    public void O(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int i5 = i4 + 2;
        int[] iArr = this.f15086q;
        if (iArr.length <= i5) {
            return;
        }
        iArr[i5] = i3;
        int i6 = iArr[i4 + 1];
        if (i6 < this.T6.length) {
            m2(i2, iArr[i4], iArr[i5], i6);
        }
        super.O(i2, i3);
    }

    public void O1(int i2, double d2) {
        e eVar = new e();
        synchronized (this) {
            try {
                if (i2 == 0) {
                    int i3 = (int) (48.0d - (d2 * 2.0d));
                    h2(97, i3);
                    h2(98, i3);
                } else {
                    f2(0, 128, 1, new int[]{eVar.a(d2)});
                    f2(0, 128, 337, new int[]{eVar.a(d2)});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P1(int i2) {
        new j();
        synchronized (this) {
            try {
                if (i2 != 0) {
                    w2();
                    c2(0, 24, 1);
                } else {
                    c2(0, 24, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Q1(int i2, double d2, int i3) {
        new j();
        e eVar = new e();
        g gVar = new g();
        synchronized (this) {
            f2(0, 128, 343, new int[]{eVar.a(d2)});
            if (d2 <= -145.0d) {
                f2(1, 128, 442, new int[]{gVar.a(-145.0d, 0)});
                f2(1, 128, 432, new int[]{gVar.a(-145.0d, 0)});
                f2(0, 128, 349, new int[]{gVar.a(-145.0d, 0)});
                f2(0, 128, 351, new int[]{gVar.a(-145.0d, 0)});
            } else {
                f2(1, 128, 442, new int[]{gVar.a(0.0d, 0)});
                f2(1, 128, 432, new int[]{gVar.a(0.0d, 0)});
                f2(0, 128, 349, new int[]{gVar.a(0.0d, 0)});
                f2(0, 128, 351, new int[]{gVar.a(0.0d, 0)});
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void R0(boolean z2) {
        super.R0(z2);
        if (z2 || !this.l8) {
            return;
        }
        this.l8 = false;
        synchronized (this) {
            h2(110, 0);
            R1(0, this.R6[this.q7[0]]);
            R1(1, this.R6[this.q7[1]]);
            R1(2, this.R6[this.q7[2]]);
            R1(3, this.R6[this.q7[3]]);
            o(y0.f.V0);
        }
        y0.h.X(16, false);
        this.B7 = 0;
    }

    public void R1(int i2, int i3) {
        e eVar = new e();
        if (i2 >= 0 && i2 <= 3) {
            synchronized (this) {
                f2(1, 128, this.y8[i2], new int[]{eVar.a(i3)});
            }
        } else if (i2 == 5) {
            synchronized (this) {
                f2(1, 128, Downloads.Impl.STATUS_TOO_MANY_REDIRECTS, new int[]{eVar.a(this.S6[i3])});
            }
        }
    }

    public int[] S1(int i2, int i3, int i4) {
        int[] iArr = new int[i4];
        return this.i7.e(i4, o9, false, i2, s0.c(i3, 1), s0.c(i3, 0));
    }

    public synchronized int[] T1(int i2, int i3, int i4, int i5) {
        int[] iArr;
        int i6 = i5 * 3;
        int[] iArrE = new int[i6];
        iArr = new int[i5];
        if (i2 != 0) {
            iArrE = this.i7.e(i6, o9, false, i3, s0.c(i4, 1), s0.c(i4, 0));
        }
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = i7 * 3;
            iArr[i7] = ((iArrE[i8 + 0] << 16) & Spanned.SPAN_PRIORITY) + ((iArrE[i8 + 1] << 8) & 65280) + (iArrE[i8 + 2] & 255);
        }
        return iArr;
    }

    @Override // module.sound.AudioDevice
    public boolean U(int i2, y.b bVar) {
        boolean z2 = true;
        if (i2 == 9) {
            int[] iArr = this.f15086q;
            for (int i3 = 0; i3 < this.f15072j; i3++) {
                r1(bVar, i2, i3, iArr[(this.f15084p * i3) + 1] + x0(i3));
            }
        } else if (i2 == 10) {
            r1(bVar, i2, this.f15074k);
        } else if (i2 == 18) {
            int[] iArr2 = this.f15086q;
            for (int i4 = 0; i4 < this.f15072j; i4++) {
                r1(bVar, i2, i4, iArr2[this.f15084p * i4]);
            }
        } else if (i2 == 20) {
            int[] iArr3 = this.f15086q;
            for (int i5 = 0; i5 < this.f15072j; i5++) {
                r1(bVar, i2, i5, iArr3[(this.f15084p * i5) + 2] + y0(i5));
            }
        } else if (i2 == 53) {
            r1(bVar, i2, 69632, this.q7[0]);
            r1(bVar, i2, 73728, this.q7[1]);
            r1(bVar, i2, 135168, this.q7[2]);
            r1(bVar, i2, 139264, this.q7[3]);
            r1(bVar, i2, 65536, this.q7[4]);
        } else if (i2 == 90) {
            r1(bVar, i2, this.t8);
        } else if (i2 == 93) {
            r1(bVar, i2, this.A7);
        } else if (i2 == 26) {
            r1(bVar, i2, this.f15104z);
        } else if (i2 == 27) {
            r1(bVar, i2, 0, this.l7);
            r1(bVar, i2, 256, this.m7);
        } else if (i2 == 55) {
            r1(bVar, i2, this.o7 ? 1 : 0);
        } else if (i2 != 56) {
            switch (i2) {
                case 29:
                    r1(bVar, i2, 65536, this.u7[1]);
                    r1(bVar, i2, 131072, this.v7[1]);
                    break;
                case 30:
                    r1(bVar, i2, 65536, this.u7[0]);
                    r1(bVar, i2, 131072, this.v7[0]);
                    break;
                case 31:
                    r1(bVar, i2, 65552, this.s7[0]);
                    r1(bVar, i2, 65568, this.s7[1]);
                    r1(bVar, i2, WifiStateMachine.CMD_STATIC_IP_FAILURE, this.s7[2]);
                    r1(bVar, i2, 131104, this.s7[3]);
                    break;
                case 32:
                    r1(bVar, i2, this.p7 ? 1 : 0);
                    break;
                case 33:
                    r1(bVar, i2, this.z8);
                    break;
                case 34:
                    r1(bVar, i2, 69632, this.t7[0]);
                    r1(bVar, i2, 73728, this.t7[1]);
                    r1(bVar, i2, 135168, this.t7[2]);
                    r1(bVar, i2, 139264, this.t7[3]);
                    r1(bVar, i2, 65536, this.t7[4]);
                    r1(bVar, i2, 131072, this.t7[5]);
                    break;
                default:
                    switch (i2) {
                        case 61:
                            r1(bVar, i2, this.j7);
                            break;
                        case 62:
                            r1(bVar, i2, this.r7);
                            break;
                        case 63:
                            int[] iArr4 = this.w7;
                            if (iArr4 != null && iArr4.length > 0) {
                                int i6 = 0;
                                while (true) {
                                    int[] iArr5 = this.w7;
                                    if (i6 < iArr5.length) {
                                        r1(bVar, i2, i6, iArr5[i6]);
                                        i6++;
                                    }
                                }
                            }
                            break;
                        default:
                            switch (i2) {
                                case 68:
                                    int[] iArr6 = new int[21];
                                    int[] iArr7 = this.f8;
                                    System.arraycopy(iArr7, 0, iArr6, 0, iArr7.length);
                                    int[] iArr8 = this.g8;
                                    System.arraycopy(iArr8, 0, iArr6, 2, iArr8.length);
                                    int[] iArr9 = this.h8;
                                    System.arraycopy(iArr9, 0, iArr6, 8, iArr9.length);
                                    int[] iArr10 = this.i8;
                                    System.arraycopy(iArr10, 0, iArr6, 14, iArr10.length);
                                    for (int i7 = 0; i7 < 21; i7++) {
                                        r1(bVar, i2, i7, iArr6[i7]);
                                    }
                                    break;
                                case 69:
                                    int i8 = 0;
                                    int i9 = 0;
                                    while (true) {
                                        int[] iArr11 = this.I7;
                                        if (i8 >= iArr11.length) {
                                            int i10 = 0;
                                            while (true) {
                                                int[] iArr12 = this.J7;
                                                if (i10 >= iArr12.length) {
                                                    int i11 = 0;
                                                    while (true) {
                                                        int[] iArr13 = this.K7;
                                                        if (i11 < iArr13.length) {
                                                            r1(bVar, i2, i9, iArr13[i11]);
                                                            i9++;
                                                            i11++;
                                                        }
                                                    }
                                                } else {
                                                    r1(bVar, i2, i9, iArr12[i10]);
                                                    i9++;
                                                    i10++;
                                                }
                                            }
                                        } else {
                                            r1(bVar, i2, i9, iArr11[i8]);
                                            i9++;
                                            i8++;
                                        }
                                        break;
                                    }
                                    break;
                                case 70:
                                    int[] iArr14 = this.x7;
                                    r1(bVar, i2, iArr14[0], iArr14[1]);
                                    break;
                                default:
                                    switch (i2) {
                                        case 83:
                                            r1(bVar, i2, this.Q7);
                                            break;
                                        case 84:
                                            int i12 = 0;
                                            while (true) {
                                                int[] iArr15 = this.T7;
                                                if (i12 >= iArr15.length) {
                                                    int i13 = 0;
                                                    while (true) {
                                                        int[] iArr16 = this.T7;
                                                        if (i13 >= iArr16.length) {
                                                            int i14 = 0;
                                                            while (true) {
                                                                int[] iArr17 = this.T7;
                                                                if (i14 >= iArr17.length) {
                                                                    int i15 = 0;
                                                                    while (true) {
                                                                        int[] iArr18 = this.T7;
                                                                        if (i15 < iArr18.length) {
                                                                            r1(bVar, i2, (iArr18.length * 3) + i15, this.W7[i15]);
                                                                            i15++;
                                                                        }
                                                                    }
                                                                } else {
                                                                    r1(bVar, i2, (iArr17.length * 2) + i14, this.V7[i14]);
                                                                    i14++;
                                                                }
                                                            }
                                                        } else {
                                                            r1(bVar, i2, iArr16.length + i13, this.U7[i13]);
                                                            i13++;
                                                        }
                                                    }
                                                } else {
                                                    r1(bVar, i2, i12, iArr15[i12]);
                                                    i12++;
                                                }
                                                break;
                                            }
                                            break;
                                        case 85:
                                            r1(bVar, i2, this.s8 ? 1 : 0);
                                            break;
                                        default:
                                            z2 = false;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            r1(bVar, i2, 0, this.j8);
            r1(bVar, i2, 16, this.k8);
        }
        return z2 ? z2 : super.U(i2, bVar);
    }

    public int U1(int i2) {
        return S1(64, i2, 1)[0] & 255;
    }

    public void V1(int i2, int i3, int i4, int i5) {
        byte bU1 = (byte) U1(1);
        byte bU2 = (byte) U1(133);
        h2(1, (byte) (i2 != 0 ? bU1 | (-128) : bU1 & 127));
        byte b2 = (byte) (i3 != 0 ? bU2 | 16 : bU2 & (-17));
        byte b3 = (byte) (i4 != 0 ? b2 | 14 : b2 & (-15));
        h2(133, (byte) (i5 != 0 ? b3 | 1 : b3 & (-2)));
    }

    @Override // module.sound.AudioDevice
    public void W0() {
        boolean z2;
        super.W0();
        Log.e("C7738N", getClass().getSimpleName() + "  setup by alex");
        this.n8 = false;
        this.o8 = true;
        ToolsJni.cmd_251_Normal_Io_Set(0, 0);
        a.i.a0(140L);
        ToolsJni.cmd_251_Normal_Io_Set(0, 1);
        a.i.a0(20L);
        this.x8 = true;
        int i2 = 0;
        do {
            if (!this.x8) {
                try {
                    Thread.sleep(520L);
                    i2++;
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
            byte bU1 = (byte) U1(256);
            Log.e("alex", " Device ID :  " + ((int) bU1));
            if (bU1 == 56) {
                this.x8 = true;
            } else {
                this.x8 = false;
            }
            z2 = this.x8;
            if (z2) {
                break;
            }
        } while (i2 < 4);
        if (z2) {
            K1();
            if (this.x8) {
                this.n8 = true;
                w0(this.f15074k);
                n2(this.f15086q);
                l(this.f15064f ? 1 : 0);
                j(null);
                a(u0.b.D);
                A1(y0.f.C0, true);
                a1(65536, this.q7[4]);
                o(this.f15104z);
                e1(256, this.m7);
                e1(0, this.l7);
                F2(69632, this.t7[0]);
                F2(73728, this.t7[1]);
                F2(135168, this.t7[2]);
                F2(139264, this.t7[3]);
                int[] iArr = this.u7;
                B0(65536, iArr[0], iArr[1]);
                int[] iArr2 = this.v7;
                B0(131072, iArr2[0], iArr2[1]);
                int i3 = !this.p7 ? 1 : 0;
                int[] iArr3 = this.X6;
                int[] iArr4 = this.w7;
                Z1(i3, 0.0d, iArr3[iArr4[0]], iArr3[iArr4[1]], iArr3[iArr4[2]], iArr4[3] / 10.0f, this.W6[iArr4[4]]);
                p2(1);
                int i4 = 0;
                while (true) {
                    int[] iArr5 = this.T7;
                    if (i4 >= iArr5.length) {
                        break;
                    }
                    q2(i4, iArr5[i4]);
                    i4++;
                }
                int i5 = 0;
                while (true) {
                    int[] iArr6 = this.T7;
                    if (i5 >= iArr6.length) {
                        break;
                    }
                    q2(iArr6.length + i5, this.U7[i5]);
                    i5++;
                }
                int i6 = 0;
                while (true) {
                    int[] iArr7 = this.T7;
                    if (i6 >= iArr7.length) {
                        break;
                    }
                    q2((iArr7.length * 2) + i6, this.V7[i6]);
                    i6++;
                }
                int i7 = 0;
                while (true) {
                    int[] iArr8 = this.T7;
                    if (i7 >= iArr8.length) {
                        break;
                    }
                    q2((iArr8.length * 3) + i7, this.W7[i7]);
                    i7++;
                }
                k1(this.z8);
                E1(0, this.f8[0]);
                E1(1, this.f8[1]);
                E1(2, this.g8[0]);
                E1(5, 1);
                E1(3, this.g8[1]);
                E1(6, 1);
                E1(4, this.g8[2]);
                E1(7, 1);
                E1(18, this.i8[4]);
                E1(19, this.i8[5]);
                E1(20, this.i8[6]);
                E1(8, this.h8[0]);
                E1(9, this.h8[1]);
                E1(10, this.h8[2]);
                E1(11, 1);
                E1(12, 1);
                E1(13, 1);
                E1(17, this.i8[3]);
                E1(16, this.i8[2]);
                E1(14, this.i8[0]);
                E1(15, this.i8[1]);
                z2();
                synchronized (this) {
                    if (SystemProperties.getBoolean("sys.lsec.dmicMono", false)) {
                        h2(48, 2);
                    }
                }
                t2();
                N0();
                this.o8 = false;
                e eVar = new e();
                g gVar = new g();
                synchronized (this) {
                    f2(0, 128, SpellChecker.WORD_ITERATOR_INTERVAL, new int[]{gVar.a(0.0d, 0)});
                    f2(0, 128, 352, new int[]{gVar.a(0.0d, 0)});
                    f2(1, 128, 544, new int[]{eVar.a(0.0d)});
                    f2(0, 128, 330, new int[]{eVar.a(0.0d)});
                }
            }
        }
    }

    public void W1(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        new j();
        k kVar = new k();
        int[] iArr = this.I7;
        int length = i2 % iArr.length;
        if (i2 < iArr.length) {
            if (iArr[length] != i3) {
                int iMax = Math.max(0, Math.min(i3, 10));
                this.I7[length] = iMax;
                y0.h.s0(69, i2, iMax);
                H0(AudioDevice.STORE.DLY_MIXER_LVL, this.I7);
            }
        } else if (i2 < iArr.length * 2) {
            int[] iArr2 = this.J7;
            if (iArr2[length] != i3) {
                iArr2[length] = i3;
                y0.h.s0(69, i2, i3);
                H0(AudioDevice.STORE.DLY_MIXER_PHASE, this.J7);
            }
        } else if (i2 < iArr.length * 3) {
            int[] iArr3 = this.K7;
            if (iArr3[length] != i3) {
                iArr3[length] = i3;
                y0.h.s0(69, i2, i3);
                H0(AudioDevice.STORE.DLY_MIXER_TAP, this.K7);
            }
        }
        synchronized (this) {
            int[] iArr4 = this.I7;
            if (i2 < iArr4.length * 2) {
                if (length == 0) {
                    i9 = this.E7[iArr4[length]];
                    i8 = 58;
                    i7 = 52;
                } else {
                    i7 = (length + 52) - 1;
                    i8 = (length + 58) - 1;
                    i9 = this.F7[iArr4[length]];
                }
                if (i2 == iArr4.length) {
                    y2(true);
                }
                double d2 = i9;
                f2(0, 128, i7, new int[]{kVar.a(d2, this.J7[length])});
                f2(0, 128, i8, new int[]{kVar.a(d2, this.J7[length])});
                if (i2 == this.I7.length) {
                    y2(false);
                }
            } else if (i2 < iArr4.length * 3) {
                if (length == 0) {
                    i5 = 8;
                    i6 = this.G7[this.K7[0]];
                    i4 = 1;
                } else {
                    i4 = (length + 1) - 1;
                    i5 = (length + 8) - 1;
                    i6 = this.K7[length] + this.H7[length];
                }
                g2(0, 144, i4, new int[]{499 - i6});
                g2(0, 144, i5, new int[]{999 - i6});
            }
        }
    }

    public void X1(int i2, int i3, int i4, int i5, int i6) {
        new j();
        k kVar = new k();
        if (i2 >= this.I7.length) {
            return;
        }
        synchronized (this) {
            int i7 = i2 + 52;
            int i8 = i2 + 58;
            if (i2 != 0) {
                i7--;
                i8--;
            }
            double d2 = i4;
            f2(0, 128, i7, new int[]{kVar.a(d2, i3)});
            f2(0, 128, i8, new int[]{kVar.a(d2, i3)});
            int i9 = i2 + 1;
            int i10 = i2 + 8;
            if (i2 != 0) {
                i9--;
                i10--;
            }
            g2(0, 144, i9, new int[]{499 - i5});
            g2(0, 144, i10, new int[]{999 - i5});
        }
    }

    public int Y1(int i2) {
        int i3;
        h hVar = new h();
        synchronized (this) {
            f2(0, 128, 510, new int[]{((i2 + 501) << 8) & 16776960});
        }
        a.i.a0(1L);
        synchronized (this) {
            i3 = T1(1, 118, 0, 1)[0];
        }
        return hVar.a(i3);
    }

    public void Z1(int i2, double d2, double d3, double d4, double d5, double d6, int i3) {
        j jVar = new j();
        i iVar = new i();
        synchronized (this) {
            try {
                if (i2 != 0) {
                    f2(0, 128, 51, new int[]{jVar.a(1)});
                } else {
                    f2(0, 128, 51, new int[]{jVar.a(0)});
                    f2(0, 128, 25, new int[]{iVar.c(-6.0d)});
                    f2(0, 128, 26, new int[]{iVar.g(d3)});
                    f2(0, 128, 37, new int[]{iVar.d(d4)});
                    f2(0, 128, 50, new int[]{iVar.b(d5)});
                    f2(0, 128, 49, new int[]{iVar.e(d6)});
                    f2(0, 128, 48, new int[]{iVar.f(d6)});
                    int[] iArrA = iVar.a(1, i3, 0.70711d, 1);
                    f2(0, 132, 27, iArrA);
                    f2(0, 132, 32, iArrA);
                    int[] iArrA2 = iVar.a(0, i3, 0.70711d, 1);
                    f2(0, 132, 38, iArrA2);
                    f2(0, 132, 43, iArrA2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // y0.e
    public void a(int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String name;
        Class cls;
        g.g gVar;
        int i3 = h0.c.G == 1 ? 2 : i2;
        int i4 = u0.b.E;
        if (i4 >= 0) {
            i3 = i4;
        }
        this.f15076l = i3;
        int i5 = this.f15060d.get(i3) & 15;
        if (i5 < 0) {
            i5 = CHANNEL.IN1.f15725a;
        }
        boolean z6 = i5 == CHANNEL.IN1.f15725a || i5 == CHANNEL.IN4.f15725a;
        d4 d4Var = k4.f16510d;
        if (d4Var == null || !d4Var.l3()) {
            z2 = false;
            z3 = z6;
        } else {
            z2 = true;
            z3 = false;
        }
        if (!z2 && i3 == 1 && (gVar = g.e.f2290a) != null && ((Chip) gVar).N()) {
            z2 = true;
            z3 = false;
        }
        boolean z7 = z3;
        boolean z8 = z3;
        if (this.f15098w) {
            if (i3 == 2) {
                z7 = false;
            } else {
                if (!z3) {
                    boolean z9 = !z2;
                    z4 = z3 ? 1 : 0;
                    z5 = z9;
                }
                name = AudioManager.class.getName();
                cls = Boolean.TYPE;
                if (d0.c(name, "setVoiceSwitch2iis", cls) != null) {
                    d0.e(AudioManager.class.getName(), this.n7, "setVoiceSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                    d0.e(AudioManager.class.getName(), this.n7, "setAudioSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                } else {
                    String name2 = AudioManager.class.getName();
                    AudioManager audioManager = this.n7;
                    Class cls2 = Integer.TYPE;
                    d0.e(name2, audioManager, "setWiredDeviceConnectionState", new Class[]{cls2, cls2, String.class, String.class}, 8, Integer.valueOf(!z5), ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
                }
                z8 = z4;
            }
            z4 = z7 ? 1 : 0;
            z5 = z7;
            name = AudioManager.class.getName();
            cls = Boolean.TYPE;
            if (d0.c(name, "setVoiceSwitch2iis", cls) != null) {
                d0.e(AudioManager.class.getName(), this.n7, "setVoiceSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                d0.e(AudioManager.class.getName(), this.n7, "setAudioSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
            } else {
                String name3 = AudioManager.class.getName();
                AudioManager audioManager2 = this.n7;
                Class cls3 = Integer.TYPE;
                d0.e(name3, audioManager2, "setWiredDeviceConnectionState", new Class[]{cls3, cls3, String.class, String.class}, 8, Integer.valueOf(!z5), ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
            }
            z8 = z4;
        }
        J1(z8);
        F1(i5);
        k2(i3 != 2 ? this.i8[0] : 0);
        int i6 = y0.f.f18085z0[i3];
        if (i6 < 0 || i6 >= 48) {
            return;
        }
        m(i6, y0.f.f18079w0[i6]);
    }

    @Override // module.sound.AudioDevice
    public void a1(int i2, int i3) {
        int i4;
        int i5 = 16 - i3;
        switch (i2) {
            case 65536:
                i4 = 4;
                break;
            case 69632:
                i4 = 0;
                break;
            case 73728:
                i4 = 1;
                break;
            case 131072:
                i4 = 5;
                break;
            case 135168:
                i4 = 2;
                break;
            case 139264:
                i4 = 3;
                break;
            default:
                i4 = -1;
                break;
        }
        if (o2(i4, i5)) {
            super.a1(i2, i3);
        }
    }

    public void a2(int i2) {
        new j();
        synchronized (this) {
            try {
                if (i2 != 0) {
                    c2(0, 51, 1);
                } else {
                    c2(0, 51, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void b1(boolean z2) {
        if (this.o7 != z2) {
            return;
        }
        boolean z3 = !z2;
        this.o7 = z3;
        if (z3) {
            j(null);
        }
        super.b1(z2);
    }

    public void b2(int i2, int i3) {
        int i4 = (i3 * 384) / 100;
        new d();
        synchronized (this) {
            try {
                if (i2 == 0) {
                    g2(1, 144, 5, new int[]{1727 - i4});
                } else if (i2 == 1) {
                    g2(1, 144, 7, new int[]{2303 - i4});
                } else if (i2 == 2) {
                    g2(1, 144, 1, new int[]{575 - i4});
                } else if (i2 == 3) {
                    g2(1, 144, 3, new int[]{1151 - i4});
                } else if (i2 == 4) {
                    g2(1, 144, 11, new int[]{3455 - i4});
                } else if (i2 == 5) {
                    g2(1, 144, 9, new int[]{2879 - i4});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // module.sound.AudioDevice
    public int[] c1() {
        int i2;
        if (!this.f15062e) {
            return null;
        }
        int[] iArr = new int[9];
        boolean z2 = false;
        for (int i3 = 0; i3 < 9; i3++) {
            iArr[i3] = Y1(i3);
            z2 = z2 || iArr[i3] > -140;
        }
        boolean z3 = z2 || e0();
        if ((Configure.Property.BLUETOOTH_TYPE.d(0) == 7 && ((i2 = u0.b.D) == 3 || i2 == 2)) || u0.b.D == 1) {
            z3 = true;
        }
        if (this.J) {
            if (z3) {
                if (this.l8) {
                    this.l8 = false;
                    synchronized (this) {
                        h2(110, 0);
                        R1(0, this.R6[this.q7[0]]);
                        R1(1, this.R6[this.q7[1]]);
                        R1(2, this.R6[this.q7[2]]);
                        R1(3, this.R6[this.q7[3]]);
                        o(y0.f.V0);
                    }
                    y0.h.X(16, false);
                }
                this.B7 = 0;
            } else {
                int i4 = this.B7;
                if (i4 < 7) {
                    this.B7 = i4 + 1;
                }
                if (this.B7 == 6) {
                    this.l8 = true;
                    synchronized (this) {
                        int[] iArr2 = this.R6;
                        R1(0, iArr2[iArr2.length - 1]);
                        int[] iArr3 = this.R6;
                        R1(1, iArr3[iArr3.length - 1]);
                        int[] iArr4 = this.R6;
                        R1(2, iArr4[iArr4.length - 1]);
                        int[] iArr5 = this.R6;
                        R1(3, iArr5[iArr5.length - 1]);
                        R1(5, 0);
                        h2(110, 96);
                    }
                    y0.h.X(16, true);
                }
            }
        }
        int[] iArr6 = new int[9];
        for (int i5 = 0; i5 < 9; i5++) {
            iArr6[i5] = iArr[i5] + 145;
            iArr6[i5] = (iArr6[i5] * 255) / 145;
            iArr6[i5] = o0.a(iArr6[i5], 0, 255);
        }
        return iArr6;
    }

    public void c2(int i2, int i3, int i4) {
        j jVar = new j();
        y2(true);
        synchronized (this) {
            try {
                if (i4 != 0) {
                    f2(i2, 128, i3, new int[]{jVar.a(0)});
                } else {
                    f2(i2, 128, i3, new int[]{jVar.a(1)});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y2(false);
    }

    public void d2(double d2) {
        e eVar = new e();
        synchronized (this) {
            f2(0, 128, 8, new int[]{eVar.a(d2)});
        }
    }

    public int e2(int i2, int i3, int[] iArr) {
        return v2(o9, new int[]{i2, s0.c(i3, 1), s0.c(i3, 0)}, iArr);
    }

    @Override // module.sound.AudioDevice
    public void f1(boolean z2) {
        super.f1(z2);
    }

    public synchronized int f2(int i2, int i3, int i4, int[] iArr) {
        if (!this.n8) {
            return 0;
        }
        int[] iArr2 = new int[iArr.length * 3];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = i5 * 3;
            iArr2[i6 + 0] = (iArr[i5] >> 16) & 255;
            iArr2[i6 + 1] = (iArr[i5] >> 8) & 255;
            iArr2[i6 + 2] = iArr[i5] & 255;
        }
        v2(o9, new int[]{i3, (i4 >> 8) & 255, i4 & 255}, iArr2);
        return i2 == 0 ? v2(o9, new int[]{164}, 0, 0) : v2(o9, new int[]{165}, 0, 0);
    }

    public synchronized int g2(int i2, int i3, int i4, int[] iArr) {
        if (!this.n8) {
            return 0;
        }
        int[] iArr2 = new int[iArr.length * 3];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = i5 * 3;
            iArr2[i6 + 0] = (iArr[i5] >> 16) & 255;
            iArr2[i6 + 1] = (iArr[i5] >> 8) & 255;
            iArr2[i6 + 2] = iArr[i5] & 255;
        }
        v2(o9, new int[]{i3, (i4 >> 8) & 255, i4 & 255}, iArr2);
        return i2 == 0 ? v2(o9, new int[]{162}, 0, 0) : v2(o9, new int[]{163}, 0, 0);
    }

    public int h2(int i2, int i3) {
        return e2(192, i2, new int[]{i3});
    }

    @Override // module.sound.AudioDevice
    public void i1(int i2, int i3) {
    }

    public int i2(int[] iArr, int... iArr2) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 ^= ((byte) (i3 & 255)) << 8;
            for (int i4 = 0; i4 < 8; i4++) {
                i2 = ((i2 & 32768) != 0 ? (i2 << 1) ^ 4129 : i2 << 1) & 65535;
            }
        }
        for (int i5 : iArr2) {
            i2 = (((byte) (i5 & 255)) << 8) ^ i2;
            for (int i6 = 0; i6 < 8; i6++) {
                i2 = ((i2 & 32768) != 0 ? (i2 << 1) ^ 4129 : i2 << 1) & 65535;
            }
        }
        return i2;
    }

    @Override // module.sound.AudioDevice, y0.e
    public void j(int[] iArr) {
        if (iArr != null) {
            Log.e("ak7738", "  field2Ic: " + b0.e(iArr, 0, iArr.length));
        }
        if (iArr != null) {
            Log.e("ak7738", " field2Ic1------ loaded: " + this.f15062e + "  speakerLinkage: " + this.o7);
        }
        if (!this.f15062e || this.l8) {
            return;
        }
        int iA = o0.a(y0.f.L0, 0, 16);
        int iA2 = o0.a(y0.f.M0, 0, 16);
        if (h0.c.G != 0 && u0.b.m2) {
            int[] iArrL2 = k4.f16510d.L2();
            int i2 = iArrL2[0];
            iA2 = iArrL2[1];
            iA = i2;
        }
        int iMax = Math.max(iA, iA2);
        int i3 = 16 - iA;
        int iMax2 = Math.max(i3, iA2);
        int i4 = 16 - iA2;
        int iMax3 = Math.max(iA, i4);
        int iMax4 = Math.max(i3, i4);
        a1(69632, iMax);
        a1(73728, iMax2);
        a1(135168, iMax3);
        a1(139264, iMax4);
        super.j(null);
    }

    @Override // module.sound.AudioDevice
    public int j0(int i2) {
        int i3 = this.f15060d.get(i2);
        if (i3 < 0) {
            i3 = CHANNEL.IN1.f15725a;
        }
        return i3 == CHANNEL.IN1.f15725a ? 1 : 0;
    }

    @Override // module.sound.AudioDevice
    public void j1(int i2, int i3) {
        boolean z2 = false;
        if (i3 > 100 || i3 < 0) {
            i3 = 0;
        }
        switch (i2) {
            case 65536:
                int[] iArr = this.t7;
                z2 = i3 != iArr[4];
                iArr[4] = i3;
                break;
            case 69632:
                int[] iArr2 = this.t7;
                boolean z3 = i3 != iArr2[0];
                iArr2[0] = i3;
                z2 = z3;
                break;
            case 73728:
                int[] iArr3 = this.t7;
                z2 = i3 != iArr3[1];
                iArr3[1] = i3;
                break;
            case 131072:
                int[] iArr4 = this.t7;
                z2 = i3 != iArr4[5];
                iArr4[5] = i3;
                break;
            case 135168:
                int[] iArr5 = this.t7;
                z2 = i3 != iArr5[2];
                iArr5[2] = i3;
                break;
            case 139264:
                int[] iArr6 = this.t7;
                z2 = i3 != iArr6[3];
                iArr6[3] = i3;
                break;
            case 1073741824:
                int[] iArr7 = this.t7;
                z2 = (i3 == iArr7[0] && i3 == iArr7[1] && i3 == iArr7[2] && i3 == iArr7[3] && i3 == iArr7[4] && i3 == iArr7[5]) ? false : true;
                j1(69632, i3);
                j1(73728, i3);
                j1(135168, i3);
                j1(139264, i3);
                j1(65536, i3);
                j1(131072, i3);
                break;
        }
        F2(i2, i3);
        if (z2) {
            H0(AudioDevice.STORE.SURRLEVEL, this.t7);
            super.j1(i2, i3);
        }
    }

    public boolean j2(int[] iArr, int i2) {
        int[] iArrU2;
        return i2 == 0 || (iArrU2 = u2(i2)) == null || !Arrays.equals(iArr, iArrU2);
    }

    @Override // module.sound.AudioDevice
    public void k1(int i2) {
        new j();
        int i3 = i2 > 2 ? 0 : i2;
        if (i3 == 0) {
            c2(0, 64, 0);
            a.f.p().t(LogType.AUDIO, String.format(" 关闭混响------", new Object[0]));
        } else if (i3 == 1) {
            c2(0, 64, 1);
            a.f.p().t(LogType.AUDIO, String.format("进入混响  1--- ", new Object[0]));
            X1(0, this.J7[0], this.E7[this.I7[0]], this.G7[this.K7[0]], 0);
            X1(2, 0, this.E7[4], 0, 0);
            X1(3, 0, this.E7[0], 0, 0);
            X1(4, 0, this.E7[0], 0, 0);
            X1(5, 0, this.E7[0], 0, 0);
            X1(6, 0, this.E7[0], 0, 0);
        } else if (i3 == 2) {
            c2(0, 64, 1);
            a.f.p().t(LogType.AUDIO, String.format("进入混响  2--- ", new Object[0]));
            X1(1, this.J7[1], this.F7[this.I7[1]], this.H7[1] + this.K7[1], 0);
            X1(2, this.J7[2], this.F7[this.I7[2]], this.H7[2] + this.K7[2], 0);
            X1(3, this.J7[3], this.F7[this.I7[3]], this.K7[3] + this.H7[3], 0);
            X1(4, this.J7[4], this.F7[this.I7[4]], this.H7[4] + this.K7[4], 0);
            X1(5, this.J7[5], this.F7[this.I7[5]], this.K7[5] + this.H7[5], 0);
            X1(6, this.J7[6], this.F7[this.I7[6]], this.K7[6] + this.H7[6], 0);
        }
        if (this.z8 == i3) {
            return;
        }
        this.z8 = i3;
        super.k1(i3);
        int i4 = this.z8;
        if (i4 == 1 || i4 == 2) {
            C2();
        }
    }

    public final void k2(int i2) {
        j jVar = new j();
        c cVar = new c();
        y2(true);
        synchronized (this) {
            try {
                if (i2 == 0) {
                    f2(1, 128, 206, new int[]{cVar.c(1)});
                } else {
                    f2(1, 128, 206, new int[]{cVar.c(0)});
                }
                if (i2 == 1) {
                    f2(1, 128, 456, new int[]{jVar.a(0)});
                } else {
                    f2(1, 128, 456, new int[]{jVar.a(1)});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y2(false);
    }

    @Override // module.sound.AudioDevice, y0.e
    public void l(int i2) {
        this.f15064f = i2 == 1;
        super.l(i2);
        H1(this.f15064f ? 1 : 0);
    }

    @Override // module.sound.AudioDevice
    public void l1(boolean z2) {
        if (this.p7 == z2) {
            return;
        }
        this.p7 = z2;
        a2(z2 ? 1 : 0);
        super.l1(z2);
    }

    public final void l2(int i2) {
        if (i2 != this.A7) {
            i2 = o0.a(i2, -30, 36);
            this.A7 = i2;
            D2();
            SystemProperties.set("persist.dspmic.gain", String.valueOf(i2));
        }
        y0.h.s0(93, i2);
    }

    @Override // y0.e
    public void m(int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 >= 48 || (i4 = u0.b.D) < 0 || i4 >= 20 || y0.f.f18085z0[i4] != i2) {
            return;
        }
        G1(o0.a(i3, 0, 10));
    }

    @Override // module.sound.AudioDevice
    public void m0() {
        super.m0();
        this.p7 = Y(AudioDevice.STORE.SURRON, 0) == 1;
        this.t7 = Z(AudioDevice.STORE.SURRLEVEL, this.t7);
        this.z8 = Y(AudioDevice.STORE.SURRMOED, this.z8);
        this.l7 = Y(AudioDevice.STORE.SBWLFREQ, this.l7);
        this.m7 = Y(AudioDevice.STORE.SBWHFREQ, this.m7);
        this.j7 = Y(AudioDevice.STORE.SUBWOOF_QVAL, 32);
        this.w7 = Z(AudioDevice.STORE.STEREO_PAEAM, this.w7);
        this.q7 = Z(AudioDevice.STORE.SPEAKER_GAINS, this.q7);
        this.r7 = Z(AudioDevice.STORE.NOISE_GATE, this.r7);
        this.u7[0] = Y(AudioDevice.STORE.P2BFFREQ, 0);
        this.u7[1] = Y(AudioDevice.STORE.P2BFGAIN, 0);
        this.v7[0] = Y(AudioDevice.STORE.P2BRFREQ, 0);
        this.v7[1] = Y(AudioDevice.STORE.P2BRGAIN, 0);
        this.s7[0] = Y(AudioDevice.STORE.HPFFA, 20);
        this.s7[1] = Y(AudioDevice.STORE.HPFFB, 200);
        this.s7[2] = Y(AudioDevice.STORE.HPFRA, 20);
        this.s7[3] = Y(AudioDevice.STORE.HPFRB, 200);
        this.x7 = Z(AudioDevice.STORE.SURR_FIELD, this.x7);
        this.f8 = Z(AudioDevice.STORE.CSAUTO_SRS, this.f8);
        this.g8 = Z(AudioDevice.STORE.CSAUTO_FOC, this.g8);
        this.h8 = Z(AudioDevice.STORE.CSAUTO_TRUBASS, this.h8);
        this.i8 = Z(AudioDevice.STORE.CSAUTO_OTHERS, this.i8);
        if (SystemProperties.getBoolean("sys.lsec.dts_default_close", false)) {
            this.i8[0] = 0;
        }
        if (SystemProperties.getBoolean("sys.lsec.phantom_default_close", false)) {
            this.i8[3] = 0;
        }
        this.I7 = Z(AudioDevice.STORE.DLY_MIXER_LVL, this.I7);
        this.J7 = Z(AudioDevice.STORE.DLY_MIXER_PHASE, this.J7);
        this.K7 = Z(AudioDevice.STORE.DLY_MIXER_TAP, this.K7);
        this.T7 = Z(AudioDevice.STORE.FILTER_CEN, this.T7);
        this.U7 = Z(AudioDevice.STORE.FILTER_FRT, this.U7);
        this.V7 = Z(AudioDevice.STORE.FILTER_REAR, this.V7);
        this.W7 = Z(AudioDevice.STORE.FILTER_SUB, this.W7);
        this.s8 = Y(AudioDevice.STORE.OPTICAL_DIRECT, s0.m("sys.lsec.opticalDirectDef", 1)) == 1;
        this.t8 = Y(AudioDevice.STORE.OPTICAL_TYPE, SystemProperties.getInt("sys.lsec.optType", 1));
        this.m8 = Configure.Property.EQ_CONFIG.b(false);
        int i2 = SystemProperties.getInt("persist.dspmic.gain", 26);
        this.A7 = i2;
        this.A7 = o0.a(i2, -30, 36);
    }

    public void m2(int i2, int... iArr) {
        if (i2 < 0 || i2 >= this.f15072j || iArr.length != this.f15084p) {
            return;
        }
        int iMin = Math.min(this.T6.length - 1, iArr[2]);
        if (i2 < 17) {
            I1(i2, 1, iArr[0], iArr[1] / 10.0f, this.T6[iMin]);
        } else {
            I1(i2, 0, iArr[0], iArr[1] / 10.0f, this.T6[iMin]);
        }
    }

    public void n2(int[] iArr) {
        int length = iArr.length / this.f15084p;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f15084p;
            m2(i2, iArr[i2 * i3], iArr[(i2 * i3) + 2], iArr[(i3 * i2) + 1]);
        }
    }

    @Override // module.sound.AudioDevice, y0.e
    public void o(int i2) {
        R1(5, i2);
        super.o(i2);
    }

    public boolean o2(int i2, int i3) {
        boolean z2 = false;
        if (i2 >= 0) {
            int[] iArr = this.q7;
            if (i2 < iArr.length) {
                int i4 = 16 - i3;
                if (iArr[i2] != i4) {
                    iArr[i2] = i4;
                    h0 h0Var = this.f15092t;
                    AudioDevice.STORE store = AudioDevice.STORE.SPEAKER_GAINS;
                    h0Var.r(store.ordinal(), this.q7);
                    this.f15092t.e(store.ordinal());
                    z2 = true;
                }
                R1(i2, this.R6[this.q7[i2]]);
            }
        }
        return z2;
    }

    @Override // module.sound.AudioDevice
    public int p0() {
        return 120;
    }

    public void p2(int i2) {
        int iA = o0.a(i2, 0, 3);
        if (this.Q7 != iA) {
            this.Q7 = iA;
        }
        y0.h.s0(83, this.Q7);
    }

    @Override // module.sound.AudioDevice
    public int q0() {
        return -1090;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x0200  */
    /* JADX WARN: Code duplicated, block: B:134:0x0208  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    public void q2(int i2, int i3) {
        int iA;
        byte b2;
        int i4;
        int i5;
        byte b3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte b4;
        f fVar = new f();
        if (i2 < 0 || i2 >= 16) {
            return;
        }
        int i12 = i2 % 4;
        int i13 = i2 / 2;
        int i14 = i13 % 2;
        int i15 = 4;
        if (i2 % 2 == 0) {
            int i16 = i12 + 1;
            if (i2 < 4) {
                iA = i14 == 0 ? o0.a(i3, 20, 500) : o0.a(i3, 30, 200);
                int[] iArr = this.T7;
                if (iArr[i12] != iA) {
                    iArr[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = (i14 == 0 ? 1 : 100) * iA;
                i5 = i14 == 0 ? this.R7[iArr[i16]] : this.S7[iArr[i16]];
            } else {
                if (i2 >= 8) {
                    if (i2 < 12) {
                        iA = i14 == 0 ? o0.a(i3, 20, 250) : o0.a(i3, 30, 200);
                        int[] iArr2 = this.V7;
                        if (iArr2[i12] != iA) {
                            iArr2[i12] = iA;
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        i4 = (i14 == 0 ? 1 : 100) * iA;
                        i5 = i14 == 0 ? this.R7[iArr2[i16]] : this.S7[iArr2[i16]];
                    } else {
                        int iA2 = i14 == 0 ? o0.a(i3, 20, 200) : o0.a(i3, 20, 250);
                        int[] iArr3 = this.W7;
                        if (iArr3[i12] != iA2) {
                            iArr3[i12] = iA2;
                            b4 = 1;
                        } else {
                            b4 = -1;
                        }
                        i6 = iA2;
                        i7 = i14 == 0 ? this.R7[iArr3[i16]] : this.S7[iArr3[i16]];
                        b3 = b4;
                        i8 = i6;
                    }
                    i9 = this.L7[i13];
                    synchronized (this) {
                        i10 = 0;
                        while (i10 < i15) {
                            int i17 = i10;
                            int i18 = i15;
                            f2(1, 132, i9 + (i17 * 5), fVar.d(0, i7, i10, i6, 0.70711d, 10.0d, 1));
                            i10 = i17 + 1;
                            i15 = i18;
                        }
                        i11 = i15;
                    }
                    y0.h.s0(84, i2, i8);
                    if (b3 > 0) {
                        if (i2 < i11) {
                            H0(AudioDevice.STORE.FILTER_CEN, this.T7);
                            return;
                        }
                        if (i2 < 8) {
                            H0(AudioDevice.STORE.FILTER_FRT, this.U7);
                        } else if (i2 < 12) {
                            H0(AudioDevice.STORE.FILTER_REAR, this.V7);
                        } else {
                            H0(AudioDevice.STORE.FILTER_SUB, this.W7);
                        }
                    }
                }
                iA = i14 == 0 ? o0.a(i3, 20, 250) : o0.a(i3, 30, 200);
                int[] iArr4 = this.U7;
                if (iArr4[i12] != iA) {
                    iArr4[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = (i14 == 0 ? 1 : 100) * iA;
                i5 = i14 == 0 ? this.R7[iArr4[i16]] : this.S7[iArr4[i16]];
            }
        } else {
            iA = o0.a(i3, 0, 5);
            int i19 = i12 - 1;
            if (i2 < 4) {
                int[] iArr5 = this.T7;
                if (iArr5[i12] != iA) {
                    iArr5[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = (i14 == 0 ? 1 : 100) * iArr5[i19];
                i5 = i14 == 0 ? this.R7[iArr5[i12]] : this.S7[iArr5[i12]];
            } else if (i2 < 8) {
                int[] iArr6 = this.U7;
                if (iArr6[i12] != iA) {
                    iArr6[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = (i14 == 0 ? 1 : 100) * iArr6[i19];
                i5 = i14 == 0 ? this.R7[iArr6[i12]] : this.S7[iArr6[i12]];
            } else if (i2 < 12) {
                int[] iArr7 = this.V7;
                if (iArr7[i12] != iA) {
                    iArr7[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = (i14 == 0 ? 1 : 100) * iArr7[i19];
                i5 = i14 == 0 ? this.R7[iArr7[i12]] : this.S7[iArr7[i12]];
            } else {
                int[] iArr8 = this.W7;
                if (iArr8[i12] != iA) {
                    iArr8[i12] = iA;
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                i4 = iArr8[i19];
                i5 = i14 == 0 ? this.R7[iArr8[i12]] : this.S7[iArr8[i12]];
            }
        }
        i7 = i5;
        i6 = i4;
        b3 = b2;
        i8 = iA;
        i9 = this.L7[i13];
        synchronized (this) {
            i10 = 0;
            while (i10 < i15) {
                int i110 = i10;
                int i111 = i15;
                f2(1, 132, i9 + (i110 * 5), fVar.d(0, i7, i10, i6, 0.70711d, 10.0d, 1));
                i10 = i110 + 1;
                i15 = i111;
            }
            i11 = i15;
            y0.h.s0(84, i2, i8);
            if (b3 > 0) {
                if (i2 < i11) {
                    H0(AudioDevice.STORE.FILTER_CEN, this.T7);
                    return;
                }
                if (i2 < 8) {
                    H0(AudioDevice.STORE.FILTER_FRT, this.U7);
                } else if (i2 < 12) {
                    H0(AudioDevice.STORE.FILTER_REAR, this.V7);
                } else {
                    H0(AudioDevice.STORE.FILTER_SUB, this.W7);
                }
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void r0(int i2) {
        int iMax = Math.max(0, Math.min(i2, this.N6.length - 1));
        this.f15068h = iMax;
        Q1(1, x1(iMax, this.N6) / 10, 0);
    }

    public final double r2(double d2) {
        return Math.max(-10.0d, Math.min(d2 >= 0.0d ? (0.8d - (0.02d * d2)) * d2 : d2 * ((0.02d * d2) + 0.8d), Math.min(10.0d, d2)));
    }

    public double s2(int i2) {
        return ((double) i2) / 100.0d;
    }

    public final void t2() {
        int i2;
        int i3;
        D2();
        e eVar = new e();
        int i4 = SystemProperties.getInt("persist.dspref.gain", 16);
        if (s0.l("persist.fyt.ui.txz", false) && SystemProperties.getBoolean("sys.lsec.dmicMono", false)) {
            i4 -= 9;
        }
        Log.e("dspmic", "refGain : " + i4);
        int iA = o0.a(i4, -15, 32);
        synchronized (this) {
            int i5 = 12;
            if (iA > 24) {
                i2 = iA - 24;
                i3 = 12;
            } else if (iA > 12) {
                i3 = iA - 12;
                i2 = 0;
            } else {
                i5 = iA;
                i2 = 0;
                i3 = 0;
            }
            f2(0, 128, 436, new int[]{eVar.a(i2)});
            f2(0, 128, 430, new int[]{eVar.a(i3)});
            f2(0, 128, 359, new int[]{eVar.a(i5)});
        }
    }

    @Override // module.sound.AudioDevice
    public int u1() {
        return super.u1();
    }

    public int[] u2(int i2) {
        int[] iArr = new int[this.f15072j * this.f15084p];
        int[] iArrX = X(i2);
        if (iArrX != null) {
            int length = iArrX.length;
            int i3 = this.f15072j;
            int i4 = this.f15084p;
            if (length == i3 * i4) {
                System.arraycopy(iArrX, 0, iArr, 0, length);
            } else if (length < i3 * i4) {
                System.arraycopy(iArrX, 0, iArr, 0, length);
                System.arraycopy(iArrX, 0, iArr, length, (this.f15072j * this.f15084p) - length);
            }
        }
        return iArr;
    }

    @Override // module.sound.AudioDevice
    public void v0(boolean z2) {
        super.v0(z2);
        if (this.f15062e) {
            if (z2) {
                int[] iArr = this.R6;
                R1(0, iArr[iArr.length - 1]);
                int[] iArr2 = this.R6;
                R1(1, iArr2[iArr2.length - 1]);
                int[] iArr3 = this.R6;
                R1(2, iArr3[iArr3.length - 1]);
                int[] iArr4 = this.R6;
                R1(3, iArr4[iArr4.length - 1]);
                R1(5, 0);
            } else if (!this.l8) {
                j(null);
                o(y0.f.V0);
            }
            synchronized (this) {
                h2(65, z2 ? 0 : 30);
            }
        }
    }

    public final synchronized int v2(int i2, int[] iArr, int... iArr2) {
        int iD;
        iD = -1;
        for (int i3 = 0; i3 < 6; i3++) {
            iD = this.i7.d(o9, iArr, iArr2);
            if (iD > 0) {
                break;
            }
        }
        return iD;
    }

    @Override // module.sound.AudioDevice
    public void w0(int i2) {
        int[] iArrU2 = u2(i2);
        if (j2(this.f15086q, i2)) {
            System.arraycopy(iArrU2, 0, this.f15086q, 0, iArrU2.length);
            int i3 = this.f15072j;
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            for (int i4 = 0; i4 < this.f15072j; i4++) {
                int i5 = this.f15084p;
                iArr2[i4] = iArrU2[i4 * i5];
                iArr[i4] = iArrU2[(i4 * i5) + 1];
                iArr3[i4] = iArrU2[(i5 * i4) + 2];
            }
            n2(iArrU2);
            y0.h.H(iArr, iArr2, iArr3, this.f15072j, this);
        }
    }

    public final void w2() {
        synchronized (this) {
            f fVar = new f();
            f2(0, 132, 14, fVar.a(0, 4, 320, 0.70711d, m9[this.f15066g], 1));
            f2(0, 132, 19, fVar.a(0, 3, 2000, 0.70711d, n9[this.f15066g], 2));
        }
    }

    @Override // module.sound.AudioDevice
    public int x0(int i2) {
        int[] iArr = this.f15080n;
        if (iArr != null) {
            int i3 = i2 + 1;
            int i4 = this.f15084p;
            if (i3 * i4 <= iArr.length) {
                return iArr[(i3 * i4) - 1];
            }
        }
        return 0;
    }

    public void x2(boolean z2) {
        if (this.f15062e) {
            if (z2) {
                y2(true);
                this.o8 = true;
            } else {
                this.o8 = false;
                y2(false);
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void y() {
        if (this.f15066g == 0 || y0.f.f18050i == 1) {
            return;
        }
        synchronized (this) {
            f2(1, 128, 368, new int[]{256});
        }
    }

    public void y2(boolean z2) {
        if (this.f15062e && !this.o8) {
            synchronized (this) {
                e eVar = new e();
                if (z2) {
                    f2(0, 128, 330, new int[]{eVar.a(-145.0d)});
                    a.i.a0(45L);
                } else {
                    a.i.a0(3L);
                    f2(0, 128, 330, new int[]{eVar.a(0.0d)});
                }
            }
        }
    }

    public final void z2() {
        synchronized (this) {
            if (this.s8) {
                h2(55, 13);
            } else {
                h2(55, 20);
            }
        }
    }
}
