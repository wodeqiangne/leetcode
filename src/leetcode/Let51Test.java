package leetcode;

import java.util.List;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Let51Test {
    private Let51 solution;
    
    public Let51Test() {
        solution = new Let51();
    }
    
    // 简单的断言方法
    private void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected: " + expected + ", but was: " + actual);
        }
    }
    
    private void assertEquals(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected: " + expected + ", but was: " + actual);
        }
    }
    
    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true, but was false");
        }
    }
    
    public void testSolveNQueens_N1() {
        // 测试 N=1 的情况
        List<List<String>> result = solution.solveNQueens(1);
        assertEquals(1, result.size());
        assertEquals(Arrays.asList("Q"), result.get(0));
    }
    
    public void testSolveNQueens_N2() {
        // 测试 N=2 的情况，应该没有解
        List<List<String>> result = solution.solveNQueens(2);
        assertEquals(0, result.size());
    }
    
    public void testSolveNQueens_N3() {
        // 测试 N=3 的情况，应该没有解
        List<List<String>> result = solution.solveNQueens(3);
        assertEquals(0, result.size());
    }
    
    public void testSolveNQueens_N4() {
        // 测试 N=4 的情况，应该有2个解
        List<List<String>> result = solution.solveNQueens(4);
        assertEquals(2, result.size());
        
        // 验证每个解都是有效的
        for (List<String> solution : result) {
            assertTrue(isValidNQueensSolution(solution));
        }
    }
    
    public void testSolveNQueens_N8() {
        // 测试经典的 N=8 情况
        List<List<String>> result = solution.solveNQueens(8);
        assertEquals(92, result.size()); // 8皇后问题有92个解
        
        // 验证前几个解是有效的
        for (int i = 0; i < Math.min(5, result.size()); i++) {
            assertTrue(isValidNQueensSolution(result.get(i)));
        }
    }
    
    public void testSolveNQueens_N0() {
        // 测试边界情况 N=0
        List<List<String>> result = solution.solveNQueens(0);
        assertEquals(1, result.size()); // 空棋盘算作一个解
        assertEquals(0, result.get(0).size());
    }
    
    public void testSolveNQueens_ResultFormat() {
        // 测试结果格式是否正确
        List<List<String>> result = solution.solveNQueens(4);
        
        for (List<String> board : result) {
            assertEquals(4, board.size()); // 应该有4行
            for (String row : board) {
                assertEquals(4, row.length()); // 每行应该有4个字符
                // 每行应该只包含 'Q' 和 '.'
                for (char c : row.toCharArray()) {
                    assertTrue(c == 'Q' || c == '.');
                }
                // 每行应该恰好有一个皇后
                assertEquals(1, row.chars().map(c -> c == 'Q' ? 1 : 0).sum());
            }
        }
    }
    
    public void testSolveNQueens_UniqueSolutions() {
        // 测试解的唯一性
        List<List<String>> result = solution.solveNQueens(4);
        Set<List<String>> uniqueSolutions = new HashSet<>(result);
        assertEquals(result.size(), uniqueSolutions.size());
    }
    
    /**
     * 验证N皇后解是否有效
     * @param board 棋盘状态
     * @return 是否有效
     */
    private boolean isValidNQueensSolution(List<String> board) {
        int n = board.size();
        int[] queenCols = new int[n];
        
        // 找到每行皇后的位置
        for (int i = 0; i < n; i++) {
            String row = board.get(i);
            int queenCount = 0;
            for (int j = 0; j < n; j++) {
                if (row.charAt(j) == 'Q') {
                    queenCols[i] = j;
                    queenCount++;
                }
            }
            // 每行应该恰好有一个皇后
            if (queenCount != 1) {
                return false;
            }
        }
        
        // 检查列冲突
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (queenCols[i] == queenCols[j]) {
                    return false;
                }
            }
        }
        
        // 检查对角线冲突
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // 主对角线冲突
                if (Math.abs(i - j) == Math.abs(queenCols[i] - queenCols[j])) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    // 运行所有测试的main方法
    public static void main(String[] args) {
        Let51Test test = new Let51Test();
        
        try {
            System.out.println("开始运行N皇后问题测试...");
            
            test.testSolveNQueens_N1();
            System.out.println("✓ N=1 测试通过");
            
            test.testSolveNQueens_N2();
            System.out.println("✓ N=2 测试通过");
            
            test.testSolveNQueens_N3();
            System.out.println("✓ N=3 测试通过");
            
            test.testSolveNQueens_N4();
            System.out.println("✓ N=4 测试通过");
            
            test.testSolveNQueens_N0();
            System.out.println("✓ N=0 测试通过");
            
            test.testSolveNQueens_ResultFormat();
            System.out.println("✓ 结果格式测试通过");
            
            test.testSolveNQueens_UniqueSolutions();
            System.out.println("✓ 解唯一性测试通过");
            
            // N=8的测试比较耗时，单独运行
            System.out.println("开始运行N=8测试（可能需要几秒钟）...");
            test.testSolveNQueens_N8();
            System.out.println("✓ N=8 测试通过");
            
            System.out.println("\n所有测试都通过了！🎉");
            
        } catch (AssertionError e) {
            System.err.println("测试失败: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("测试过程中发生错误: " + e.getMessage());
            e.printStackTrace();
        }
    }
}