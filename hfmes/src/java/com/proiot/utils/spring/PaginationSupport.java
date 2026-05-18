package com.proiot.utils.spring;

import java.util.List;

public class PaginationSupport { 

    public final static int PAGESIZE = 30; 

    private int pageSize = PAGESIZE; 

    private List items; /***所有数据记录***/

    private int totalCount; /***总记录数***/

    private int[] indexes = new int[0]; 

    private int startIndex = 0; /***当前索引***/
    
    private int totalPages=0;
    
    private int currentPageNo=0;

    public PaginationSupport(List items, int totalCount) { 
            setPageSize(PAGESIZE); 
            setTotalCount(totalCount); 
            setItems(items);                
            setStartIndex(0); 
    } 

    public PaginationSupport(List items, int totalCount, int startIndex) { 
            setPageSize(PAGESIZE); 
            setTotalCount(totalCount); 
            setItems(items);                
            setStartIndex(startIndex); 
    } 

    public PaginationSupport(List items, int totalCount, int pageSize, int startIndex) { 
            setPageSize(pageSize); 
            setTotalCount(totalCount); 
            setItems(items); 
            setStartIndex(startIndex); 
    } 

    public List getItems() { 
            return items; 
    } 

    public void setItems(List items) { 
            this.items = items; 
    } 

    public int getPageSize() { 
            return pageSize; 
    } 

    public void setPageSize(int pageSize) { 
            this.pageSize = pageSize; 
    } 

    public int getTotalCount() { 
            return totalCount; 
    } 

    public void setTotalCount(int totalCount) { 
            if (totalCount > 0) { 
                    this.totalCount = totalCount; 
                    int count = totalCount / pageSize; 
                    if (totalCount % pageSize > 0) 
                            count++; 
                    indexes = new int[count];
                    totalPages =count;
                    System.out.println("PaginationSupport   total records:"+ totalCount+",total pages："+totalPages);
                    for (int i = 0; i < count; i++) { 
                            indexes[i] = pageSize * i; 
                    } 
            } else { 
                    this.totalCount = 0; 
            } 
    } 

    public int[] getIndexes() { 
            return indexes; 
    } 

    public void setIndexes(int[] indexes) { 
            this.indexes = indexes; 
    } 
   /***当前页索引， 数据记录序号***/
    public int getStartIndex() { 
            return startIndex; 
    } 

    public void setStartIndex(int startIndex) { 
            if (totalCount <= 0) 
                    this.startIndex = 0; 
            else if (startIndex >= totalCount) 
                    this.startIndex = indexes[indexes.length - 1]; 
            else if (startIndex < 0) 
                    this.startIndex = 0; 
            else { 
                    this.startIndex = indexes[startIndex / pageSize]; 
                    /***将记录条数索引定位到整页开始的记录开始序号**/
            } 
            currentPageNo=startIndex/pageSize+1;
    } 
   /***下一页索引，数据记录序号***/
    public int getNextIndex() { 
            int nextIndex = getStartIndex() + pageSize; 
            if (nextIndex >= totalCount) 
                    return getStartIndex(); 
            else 
                    return nextIndex; 
    } 
    /***-前一页索引, 数据记录序号***/
    public int getPreviousIndex() { 
            int previousIndex = getStartIndex() - pageSize; 
            if (previousIndex < 0) 
                    return 0; 
            else 
                    return previousIndex; 
    }

	public int getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}

	public int getCurrentPageNo() {
		return currentPageNo;
	}

	public void setCurrentPageNo(int currentPage) {
		this.currentPageNo = currentPage;
	} 

}
