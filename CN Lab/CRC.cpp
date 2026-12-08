#include <iostream>
#include <string>
using namespace std;

string xorOperation(string a, string b) {
    string result = "";

    for (int i = 1; i < a.length(); i++) {
        if (a[i] == b[i])
            result += '0';
        else
            result += '1';
    }

    return result;
}

string crcDivision(string data, string generator) {
    int n = generator.length();
    string temp = data.substr(0, n);

    for (int i = n; i <= data.length(); i++) {

        if (temp[0] == '1')
            temp = xorOperation(temp, generator);
        else
            temp = xorOperation(temp, string(n, '0'));

        if (i < data.length())
            temp += data[i];
    }

    return temp;
}

int main() {
    string data, generator;

    cout << "===== CRC ERROR DETECTION =====\n\n";

    cout << "Enter data bits: ";
    cin >> data;

    cout << "Enter generator bits: ";
    cin >> generator;

    int r = generator.length() - 1;

    string appendedData = data + string(r, '0');

    cout << "\nOriginal Data   : " << data;
    cout << "\nGenerator       : " << generator;
    cout << "\nAppended Data   : " << appendedData << endl;

    string remainder = crcDivision(appendedData, generator);

    cout << "\nCRC Remainder   : " << remainder;

    string transmittedData = data + remainder;

    cout << "\nTransmitted Data: " << transmittedData << endl;

    string received;

    cout << "\nEnter received data: ";
    cin >> received;

    string receiverRemainder = crcDivision(received, generator);

    cout << "Receiver Remainder: " << receiverRemainder << endl;

    bool error = false;

    for (char bit : receiverRemainder) {
        if (bit == '1') {
            error = true;
            break;
        }
    }

    if (error)
        cout << "\nResult: ERROR DETECTED!" << endl;
    else
        cout << "\nResult: NO ERROR DETECTED." << endl;

    return 0;
}