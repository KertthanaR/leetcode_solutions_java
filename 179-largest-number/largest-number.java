class Solution {
    public String largestNumber(int[] a) {
    String[] arr=new String[a.length];
    for(int i=0;i<a.length;i++)
        arr[i]=String.valueOf(a[i]);
    Arrays.sort(arr,(x,y)->{
        return(y+x).compareTo(x+y);
    });
    if(arr[0].equals("0"))
       return "0";
    StringBuilder ans=new StringBuilder();
    for(String s:arr)
      ans.append(s);
    return ans.toString();
    }
}