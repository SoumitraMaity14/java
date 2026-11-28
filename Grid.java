class Grid{
    public int countNegative(int[][] grid){
        int neg=0;
        for(int i=0;i<grid.length; i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]<0){
                    neg++;
                }
            }
        }
        return neg;
    }
    public static void main(String[] args) {
        int[][] grid={{1,2,-3},{3,-4,-6}};
        Grid obj=new Grid();

        int result=obj.countNegative(grid);
        System.out.println("Negative number:" +result);
    }
    
}
