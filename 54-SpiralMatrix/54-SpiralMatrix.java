// Last updated: 12/1/2026, 3:57:04 PM
1class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3        int n = matrix.length;
4        int m = matrix[0].length;
5        List<Integer> ans = new ArrayList<>();
6        int minr =0;
7        int  minc =0;
8        int maxr = n-1;
9        int maxc = m-1;
10
11        int total = n*m;
12        int c =0;
13        while(c < total){
14            for(int i = minc ;i<=maxc && c < total; i++){
15                ans.add(matrix[minr][i]);
16                c++;
17            }
18            minr++;
19
20            for(int i = minr ;i<=maxr && c < total;i++){
21                ans.add(matrix[i][maxc]);
22                c++;
23            }
24            maxc--;
25
26            for(int i = maxc ;i>= minc && c < total ;i--){
27                ans.add(matrix[maxr][i]);
28                c++;
29            }
30            maxr--;
31
32            for(int i = maxr ;i>= minr && c < total;i--){
33                ans.add(matrix[i][minc]);
34                c++;
35            }
36            minc++;
37        }
38
39        return ans;
40    }
41}