package com.github.leandrolimasi.algorithms.trees.dfs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TreeNode {

  int val;
  TreeNode left;
  TreeNode right;
}
