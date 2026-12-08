/******************************************************************************

                              Online C++ Compiler.
               Code, Compile, Run and Debug C++ program online.
Write your code in this editor and press "Run" button to compile and execute it.

*******************************************************************************/

#include <iostream>
using namespace std ;

void unipolar(string s){
    int n = s.length();
    
    for(int i = 0; i<n; i++){
        if (s[i] == '1'){
            cout<<"__";
        }
        else{
            cout<<"  ";
        
    }
      cout<<" " ; 

        
    }
    cout<<"\n";
    for(int j =0 ; j<n; j++){
        if (s[j] == '0'){
            cout<<"__";
        }
        else cout<<"  ";
       cout<<"|" ;
    }
    cout<<"\n\n";
}

void polar_nrz_L(string s){
    int n = s.length();
    cout<<"Polar NRZ-L :- "<<endl;
    for(int i = 0; i<n; i++){
        if(s[i] == '0'){
            cout<<"__";
        }
        else cout<<"  ";
        cout<<" ";
    }
    cout<<"\n";
    for(int j=0 ; j<n; j++){
        if(s[j] == '1'){
            cout<<"__";
        }
        else cout<<"  ";
        cout<<"|";
    }
    cout<<"\n\n";
}

void polar_nrz_I(string s){
    string b ;
    cout<<"polar_nrz_I :- "<<endl;
    b=s[0]=='1'?'0':'1';
    for(int i =1; i<s.length(); i++ ){
        if(s[i] == '1'){
            b+= s[i-1] == '0'?'1':'0';
        }
        else b+=b[i-1];
    }
    unipolar(b);
}

void manchester(string s){
    int n = s.length();
    for(int i = 0; i<n; i++){
        if (s[i] == '1'){
            cout<<"   __";
        }
        else{
            cout<<"__   ";
        
    } 
       cout<<" ";
    }cout<<endl;
    
    for(int i = 0; i<n; i++){
        cout<<"  |  ";
        cout<<":";
    }cout<<endl;
    for(int i = 0; i<n; i++){
        if (s[i] == '1'){
            cout<<"__|  ";
        }
        else{
            cout<<"  |__";
        
    }
    cout<<":";
}
cout<<endl;
cout<<endl;
}

void diff_manchester(string s){
    int n = s.length();
    string b(n , ' ');
    for(int i=0; i<n; i++){
        
        if(s[i]=='1' && s[i+1]=='0') {b[i]='0';}
        else b[i]=s[i];
    }
    b[0]='1';
    manchester(b);
}

int main()
{
    string a = "100110";
    cout<<"unipolar :- "<<endl;
    unipolar(a);
    polar_nrz_L(a);
    polar_nrz_I(a);
    manchester(a);
    diff_manchester(a);
    return 0;
}