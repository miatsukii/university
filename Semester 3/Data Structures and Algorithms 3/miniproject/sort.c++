#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct Product{
    string name;
    string category;
    float priceDA;
    int quantity;
    string brand;
    string modelNumber;
};

vector <Product> products = {
    {"Keyboard  ", "Peripheral", 3500.00, 040, "Logitech", "K120      "},
    {"Mouse     ", "Peripheral", 2500.00, 060, "HP      ", "M100      "},
    {"Monitor   ", "Display   ", 24000.0, 015, "Samsung ", "S24F350   "},
    {"Headset   ", "Audio     ", 3500.00, 025, "Razer   ", "Blackshark"},
    {"USB Drive ", "Storage   ", 1200.00, 180, "SanDisk ", "UltraFit  "},
    {"Webcam    ", "Camera    ", 7000.00, 030, "Logitech", "C270      "},
    {"Microphone", "Audio     ", 7000.00, 020, "Blue    ", "Snowball  "},
};

void displayProducts(const vector<Product>& products);

void quickSortHelper(vector<float>& arr)
{
    int n = arr.size();
    if (n <= 3) return;

    float pivotPrice = arr[0];
    float pivotQty   = arr[1];
    float pivotIndex = arr[2];

    vector<float> less, greater;

    for (int i = 3; i < n; i += 3)
    {
        float price = arr[i];
        float qty   = arr[i + 1];
        float index = arr[i + 2];

        if (price < pivotPrice || (price == pivotPrice && qty > pivotQty))
        {
            less.push_back(price);
            less.push_back(qty);
            less.push_back(index);
        }
        else
        {
            greater.push_back(price);
            greater.push_back(qty);
            greater.push_back(index);
        }
    }

    quickSortHelper(less);
    quickSortHelper(greater);

    arr.clear();
    arr.insert(arr.end(), less.begin(), less.end());
    arr.push_back(pivotPrice);
    arr.push_back(pivotQty);
    arr.push_back(pivotIndex);
    arr.insert(arr.end(), greater.begin(), greater.end());
}

void quickSortProductsPriceA_QuantityD(float arr[], int n){

    vector<float> temp(arr, arr + n);
    quickSortHelper(temp);

    vector<Product> sortedproducts;
    for (int i = 0; i < n; i += 3) {
        int index = static_cast<int>(temp[i+2]);
        sortedproducts.push_back(products[index]);
    }
    // displayProducts(sortedproducts);
    products = sortedproducts;

}

void selectionSortProductsByNameOrModel(vector<Product>& products, string criterion){
    
    int n = products.size();
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (criterion == "name") {
                if (products[j].name.compare(products[minIndex].name) < 0) {
                    minIndex = j;
                }
            } else if (criterion == "modelNumber") {
                if (products[j].modelNumber.compare(products[minIndex].modelNumber) < 0) {
                    minIndex = j;
                }
            }
        }
        swap(products[i], products[minIndex]);
    }
    // displayProducts(products);
}

void displayProducts(const vector<Product>& products){
    cout << "\nName\t\t\tCategory\t\tPrice(DA)\tQty\tBrand\t\t\tModel\n";
    cout << "-----------------------------------------------------------------------------------------------------------\n";
    for (const auto& p : products){
        cout << p.name << "\t\t"
             << p.category << "\t\t"
             << p.priceDA << "\t\t"
             << p.quantity <<"\t"
             << p.brand << "\t\t"
             << p.modelNumber << endl;
    }
}

int main(){
    
    cout << "Products before sorting: ";
    displayProducts(products);
    cout << "\nProducts after sorting by Price(Ascending) and Quantity(Descending): ";

    int n = products.size();
    float arr[3*n];
    for (int i = 0; i < n; i++){
        arr[3*i] = products[i].priceDA;
        arr[3*i + 1] = static_cast<float>(products[i].quantity);
        arr[3*i + 2] = static_cast<float>(i);
    }

    quickSortProductsPriceA_QuantityD(arr, 3*n);
    displayProducts(products);
    cout << "\nProducts after sorting by Name (Lexicographic): ";
    selectionSortProductsByNameOrModel(products, "name");
    displayProducts(products);
    cout << "\nProducts after sorting by Model Number (Lexicographic): ";
    selectionSortProductsByNameOrModel(products, "modelNumber");
    displayProducts(products);
}