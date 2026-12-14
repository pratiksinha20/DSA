// Calculate maximum inverse pyramid height based on three cells above
                    // Take minimum of upper-left, directly above, and upper-right cells, then add 
                    1
                    dp[row][col] = Math.min(dp[row - 1][col - 1], 
                                   Math.min(dp[row - 1][col], 
                                           dp[row - 1][col + 1])) + 1;
                    // Add count of inverse pyramids with apex at current position
                    totalPyramids += dp[row][col];
                }
            }
        }
      
        return totalPyramids;
    }
}