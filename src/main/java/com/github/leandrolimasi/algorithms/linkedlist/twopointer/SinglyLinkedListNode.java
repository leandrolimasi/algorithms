package com.github.leandrolimasi.algorithms.linkedlist.twopointer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SinglyLinkedListNode {

  int data;
  SinglyLinkedListNode next;
}
