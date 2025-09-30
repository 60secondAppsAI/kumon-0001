<template> 


    <div>
        <div class="row card-container">
            <div class="col timetable-card" v-for="timetable in timetables" :key="timetable.timetableId">
                <div class="timetable-info">
                
                         <div class="timetable-image">
                            <img :src="require('@/assets/a01.png')" alt="Timetable image" class="timetable-img" />
                        </div>

        		<div class="timetable-name"><a :href="'#timetable/' +  timetable.timetableId"  target="_blank" class="timetable-link">{{ timetable.day }}</a></div>
		  	        		<div class="timetable-detail">{{ timetable.time }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        timetables: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.timetable-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.timetable-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.timetable-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.timetable-info {
    margin-top: 0px;
}

.timetable-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.timetable-details p {
    margin-top: 0px;
    text-align: left;
}

.timetable-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.timetable-image {
	height: 200px;

}

.timetable-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
