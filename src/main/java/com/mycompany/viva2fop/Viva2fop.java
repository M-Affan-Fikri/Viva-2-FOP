package com.mycompany.viva2fop;
import java.util.Scanner;

public class Viva2fop {

    private static final int[][] LOCKER_DIMENSIONS = {
        {10, 20, 30}, // 0: Small
        {20, 30, 40}, // 1: Medium
        {30, 40, 50}  // 2: Large
    };

    private static final String[] LOCKER_NAMES = {
        "Small", "Medium", "Large"
    };

    public static void sortDimensions(int[] dimensions) {
        if (dimensions == null || dimensions.length < 2) {
            return;
        }
        for (int i = 0; i < dimensions.length - 1; i++) {
            for (int j = 0; j < dimensions.length - 1 - i; j++) {
                if (dimensions[j] > dimensions[j + 1]) {
                    int temp = dimensions[j];
                    dimensions[j] = dimensions[j + 1];
                    dimensions[j + 1] = temp;
                }
            }
        }
    }

    public static boolean canFit(int[] parcel, int[] locker) {
        int[] sortedParcel = {parcel[0], parcel[1], parcel[2]};
        int[] sortedLocker = {locker[0], locker[1], locker[2]};

        sortDimensions(sortedParcel);
        sortDimensions(sortedLocker);

        for (int i = 0; i < 3; i++) {
            if (sortedParcel[i] > sortedLocker[i]) {
                return false;
            }
        }
        return true;
    }

    public static int assignLocker(int[] parcel, int[] available) {
        int[] sortedParcel = {parcel[0], parcel[1], parcel[2]};
        sortDimensions(sortedParcel);

        for (int size = 0; size < LOCKER_DIMENSIONS.length; size++) {
            if (canFit(sortedParcel, LOCKER_DIMENSIONS[size]) && available[size] > 0) {
                available[size]--;
                return size;
            }
        }
        return -1;
    }

    private static int readInRange(Scanner scanner, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Please enter an integer between " + min + " and " + max + ".");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] available = new int[3];
        while (true) {
            System.out.print("Enter available lockers (Small Medium Large): ");
            if (scanner.hasNextInt()) {
                int s = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    int m = scanner.nextInt();
                    if (scanner.hasNextInt()) {
                        int l = scanner.nextInt();
                        if (s >= 0 && s <= 20 && m >= 0 && m <= 20 && l >= 0 && l <= 20) {
                            available[0] = s;
                            available[1] = m;
                            available[2] = l;
                            break;
                        }
                    } else {
                        scanner.next();
                    }
                } else {
                    scanner.next();
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Each locker count must be between 0 and 20.");
        }

        int numParcels = readInRange(scanner, "Enter numbers of parcels: ", 1, 20);
        int[][] parcels = new int[numParcels][3];

        for (int i = 0; i < numParcels; i++) {
            while (true) {
                System.out.print("Parcel " + (i + 1) + " dimensions: ");
                if (scanner.hasNextInt()) {
                    int d1 = scanner.nextInt();
                    if (scanner.hasNextInt()) {
                        int d2 = scanner.nextInt();
                        if (scanner.hasNextInt()) {
                            int d3 = scanner.nextInt();
                            if (d1 >= 1 && d1 <= 100 && d2 >= 1 && d2 <= 100 && d3 >= 1 && d3 <= 100) {
                                parcels[i][0] = d1;
                                parcels[i][1] = d2;
                                parcels[i][2] = d3;
                                break;
                            }
                        } else {
                            scanner.next();
                        }
                    } else {
                        scanner.next();
                    }
                } else {
                    scanner.next();
                }
                System.out.println("Invalid dimensions. Each dimension must be between 1 and 100.");
            }
        }

        for (int i = 0; i < numParcels; i++) {
            int assigned = assignLocker(parcels[i], available);
            if (assigned != -1) {
                System.out.println("Parcel " + (i + 1) + ": " + LOCKER_NAMES[assigned] + " locker assigned.");
            } else if (!canFit(parcels[i], LOCKER_DIMENSIONS[2])) {
                System.out.println("Parcel " + (i + 1) + ": Parcel exceeds all locker sizes.");
            } else {
                System.out.println("Parcel " + (i + 1) + ": No suitable locker available.");
            }
        }

        System.out.println("Remaining lockers:");
        for (int i = 0; i < 3; i++) {
            System.out.println(LOCKER_NAMES[i] + ": " + available[i]);
        }

        scanner.close();
    }
}