package com.human.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ProductPageVO {
    private int page=1;
    private int totalCount;
    private int size=10;

    private int offset;
    private int totalPage;
    private int pageBlock=10;

    private int startPage;
    private int endPage;

    private boolean prev;
    private boolean next;

    public int getOffset(){
        offset=(page-1)*size;
        return offset;
    }
    public void pageInfo(int totalCount) {
        this.totalCount = totalCount;
        this.totalPage=(int)Math.ceil((double)totalCount/size);
        this.endPage=(int)Math.ceil((double)page/pageBlock)*pageBlock;
        this.startPage=endPage-pageBlock+1;

        if(endPage>totalPage){
            endPage=totalPage;
        }
        this.prev=startPage>1;
        this.next=endPage<totalPage;
    }

}
