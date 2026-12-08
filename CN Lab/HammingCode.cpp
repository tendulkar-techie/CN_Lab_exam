#include<iostream>
#include<cmath>
using namespace std;

int main(){
    int m, r = 0;

    cout << "Enter number of data bits: ";
    cin >> m;

    int data[m];

    cout << "Enter data bits: ";
    for (int i = 0; i < m; i++) {
        cin >> data[i];
    }

    while (pow(2, r) < m + r + 1) {
        r++;
    }

    int n = m + r;
    int code[n + 1] = {0};

    int j = 0;

    for (int i = 1; i <= n; i++) {
        if ((i & (i - 1)) != 0) {
            code[i] = data[j++];
        }
    }

    for (int i = 0; i < r; i++) {
        int parityPos = 1 << i;
        int parity = 0;

        for (int j = 1; j <= n; j++) {
            if (j & parityPos) {
                parity ^= code[j];
            }
        }

        code[parityPos] = parity;
    }

    cout << "\nHamming Code: ";
    for (int i = 1; i <= n; i++) {
        cout << code[i];
    }

    cout << "\n\nEnter received code: ";
    for (int i = 1; i <= n; i++) {
        cin >> code[i];
    }

    int errorPos = 0;

    for (int i = 0; i < r; i++) {
        int parityPos = 1 << i;
        int parity = 0;

        for (int j = 1; j <= n; j++) {
            if (j & parityPos) {
                parity ^= code[j];
            }
        }

        if (parity) {
            errorPos += parityPos;
        }
    }

    if (errorPos == 0) {
        cout << "No error detected.\n";
    }
    else {
        cout << "Error detected at position: "
             << errorPos << endl;

        code[errorPos] ^= 1;

        cout << "Corrected code: ";
        for (int i = 1; i <= n; i++) {
            cout << code[i];
        }
        cout << endl;
    }

    return 0;    

}