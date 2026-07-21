#include <bits/stdc++.h>
using namespace std;

int longestValidSubs(string input) {
    stack<int> container;
    int maxi = 0;

    container.push(-1);

    for (int i = 0; i < input.length(); i++) {
        if (input[i] == '(') {
            container.push(i);
        } else {
            container.pop();

            if (container.empty()) {
                container.push(i);
            } else {
                int len = i - container.top();
                if (len > maxi) {
                    maxi = len;
                }
            }
        }
    }

    return maxi;
}

int main() {
    string input = ")()())";

    cout << longestValidSubs(input);

    return 0;
}
