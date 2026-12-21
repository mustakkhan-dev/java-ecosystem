// Functional Merge Sort in Scala 3
def merge(left: List[Int], right: List[Int]): List[Int] = (left, right) match
  case (Nil, r) => r
  case (l, Nil) => l
  case (lh :: lt, rh :: rt) =>
    if lh <= rh then lh :: merge(lt, right)
    else rh :: merge(left, rt)

def mergeSort(xs: List[Int]): List[Int] =
  val n = xs.length / 2
  if n == 0 then xs
  else
    val (left, right) = xs.splitAt(n)
    merge(mergeSort(left), mergeSort(right))

@main def runScalaMergeSort(): Unit =
  val data = List(64, 25, 12, 22, 11, 90, 34)
  println(s"Original: $data")
  println(s"Sorted:   ${mergeSort(data)}")
