#include<stdio.h>
#include<stdlib.h>

void Selection_Sort(int a[],int n)
{
    int i,j,temp,min;
    for(i=0;i<n;i++)
    {
        min=i;
        for(j=i+1;j<n;j++)
        {
            if(a[j]<a[min])
            {
                min=j;
            }
        }
        temp=a[i];
        a[i]=a[min];
        a[min]=temp;
    }
}

void Bubble_Sort(int a[],int n)
{
    int i,j,temp;
    for(i=0;i<n-1;i++)
    {
        for(j=0;j<n-i-1;j++)
        {
            if(a[j+1]<a[j])
            {
                temp=a[j];
                a[j]=a[j+1];
                a[j+1]=temp;
            }
        }
    }
}

void Insertion_Sort(int a[],int n)
{
    int i,j,key;
    for(i=1;i<n;i++)
    {
        key=a[i];
        j=i-1;
        while(j>=0 && a[j]>key)
        {
            a[j+1]=a[j];
            j--;
        }
        a[j+1]=key;
    }
}

int partition(int a[],int low,int high)
{
    int temp;
    int key=a[low],i=low+1,j=high;
    while (1)
    {
        while (i<high&&key>=a[i])
        {
            i++;
        }
        while (key<a[j])
        {
            j--;
        }
        if(i<j)
        {
            temp=a[i];
            a[i]=a[j];
            a[j]=temp;
        }
        else
        {
            temp=a[low];
            a[low]=a[j];
            a[j]=temp;
            return j;
        }
    }
}

void Quick_Sort(int a[],int low,int high)
{
    int j;
    if(low<high)
    {
        j=partition(a,low,high);
        Quick_Sort(a,low,j-1);
        Quick_Sort(a,j+1,high);
    }
}

void Merge_Sort(int a[],int low,int mid,int high)
{
    int c[100],i=low,j=mid+1,k=low;
    while (i<=mid && j<=high)
    {
        if(a[i]<=a[j])
        {
            c[k]=a[i];
            k++;
            i++;
        }
        else
        {
            c[k]=a[j];
            k++;
            j++;
        }
    }
    while (i<=mid)
    {
        c[k]=a[i];
        k++;
        i++;
    }
    while (j<=high)
    {
        c[k]=a[j];
        k++;
        j++;
    }
    for(i=low;i<=high;i++)
    {
        a[i]=c[i];
    }
}

void Divid(int a[],int low,int high)
{
    int mid;
    if(low<high)
    {
        mid=(low+high)/2;

        Divid(a,low,mid);
        Divid(a,mid+1,high);
        Merge_Sort(a,low,mid,high);
    }
}

int main()
{
    int a[100],i,n;
    int choice;
    while(1)
    {
        printf("\n\n----- SORTING MENU -----\n");
        printf("1. Selection Sort\n");
        printf("2. Bubble Sort\n");
        printf("3. Insertion Sort\n");
        printf("4. Quick Sort\n");
        printf("5. Merge Sort\n");
        printf("6. Exit\n");
        printf("Enter your choice\n");
        scanf("%d",&choice);

        if(choice==6)
        {
            exit(0);
        }
        if(choice<1 || choice>6)
        {
            printf("Invalid choice, try again\n");
            continue;
        }

        printf("Enter the size of Array\n");
        scanf("%d",&n);
        if(n<=0 || n>100)
        {
            printf("Size should be between 1 and 100\n");
            continue;
        }
        for(i=0;i<n;i++)
        {
            printf("Enter the array items %d \n",i+1);
            scanf("%d",&a[i]);
        }

        switch(choice)
        {
            case 1:
                printf("SELECTION SORT----\n");
                Selection_Sort(a,n);
                break;

            case 2:
                printf("BUBBLE SORT----\n");
                Bubble_Sort(a,n);
                break;

            case 3:
                printf("INSERTION SORT----\n");
                Insertion_Sort(a,n);
                break;

            case 4:
                printf("QUICK SORT----\n");
                Quick_Sort(a,0,n-1);
                break;

            case 5:
                printf("MERGE SORT----\n");
                Divid(a,0,n-1);
                break;
        }

        printf("The sorted array is\n");
        for(i=0;i<n;i++)
        {
            printf("%d\t",a[i]);
        }
        if(choice==5)
        {
            printf("\nThe smallest item in the array is---%d",a[0]);
            printf("\nThe largest item in the given array is----%d",a[n-1]);
        }
    }
    return 0;
}
